package com.hw.system.service.common.impl;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hw.common.core.entity.common.CustomerServiceChat;
import com.hw.common.core.utils.datahandle.QueryRequest;
import com.hw.common.core.utils.date.DateUtil;
import com.hw.common.core.utils.export.ExcelUtil;
import com.hw.common.core.web.page.TableDataInfo;
import com.hw.system.mapper.common.CustomerServiceChatMapper;
import com.hw.system.req.system.CustomerServiceChatListReq;
import com.hw.system.service.common.CustomerServiceChatService;
import com.hw.system.vo.system.excel.CustomerServiceChatExcelVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

/**
 * @Description 客服聊天记录service实现类
 * @PackageName com.hw.system.service.system.impl
 * @Classname CustomerServiceChatServiceImpl
 * @Author hewen
 * @Date 2023/12/21 17:17
 */
@Service
public class CustomerServiceChatServiceImpl extends ServiceImpl<CustomerServiceChatMapper, CustomerServiceChat>
		implements CustomerServiceChatService {

	@Override
	public TableDataInfo<CustomerServiceChat> getList(CustomerServiceChatListReq req) {
		TableDataInfo<CustomerServiceChat> dataInfo = new TableDataInfo<>();
		req.setStartTime(DateUtil.getStartTime(req.getStartTime()));
		req.setEndTime(DateUtil.getEndTime(req.getEndTime()));
		Page<CustomerServiceChat> page = QueryRequest.getPage(req);
		IPage<CustomerServiceChat> iPage = this.baseMapper.getList(req, page);
		dataInfo.setDataPage(iPage);
		return dataInfo.success();
	}

	@Override
	public TableDataInfo<CustomerServiceChat> getRecord(String userAccount) {
		TableDataInfo<CustomerServiceChat> dataInfo = new TableDataInfo<>();
		LambdaQueryWrapper<CustomerServiceChat> wrapper = new LambdaQueryWrapper<>();
		wrapper.eq(CustomerServiceChat::getUserAccount, userAccount);
		wrapper.orderByAsc(CustomerServiceChat::getCreateTime);
		List<CustomerServiceChat> chats = this.list(wrapper);
		dataInfo.setData(chats);
		dataInfo.setTotal(chats.size());
		return dataInfo.success();
	}

	@Override
	public void getRecordExportData(String userAccount, HttpServletResponse response) {
		TableDataInfo<CustomerServiceChat> dataInfo = getRecord(userAccount);
		List<CustomerServiceChatExcelVO> list = new ArrayList<>();
		for (CustomerServiceChat chat : dataInfo.getData()) {
			CustomerServiceChatExcelVO vo = new CustomerServiceChatExcelVO();
			BeanUtils.copyProperties(chat, vo);
			vo.setMsgType(getMsgTypeName(chat.getMsgType()));
			JSONObject parsed = JSONArray.parse(chat.getMsgBody()).getJSONObject(0);
			//得到消息体
			JSONObject msgContent = parsed.getJSONObject("MsgContent");
			switch (chat.getMsgType()) {
				//文本
				case CustomerServiceChat.TIMTextElem -> {
					String test = msgContent.getString("Text");
					vo.setMsgBody(test);
				}

				//表情
				//自定义消息
				case CustomerServiceChat.TIMFaceElem, CustomerServiceChat.TIMCustomElem -> {
					vo.setMsgBody(msgContent.toJSONString());
				}

				//声音
				case CustomerServiceChat.TIMSoundElem -> {
					String url = msgContent.getString("Url");
					vo.setMsgBody(url);
				}

				//图像消息
				case CustomerServiceChat.TIMImageElem -> {
					JSONArray imageInfoArray = msgContent.getJSONArray("ImageInfoArray");
					JSONObject object = imageInfoArray.getJSONObject(0);
					String url = object.getString("URL");
					vo.setMsgBody(url);
				}

				//文件消息
				case CustomerServiceChat.TIMFileElem -> {
					String url = msgContent.getString("Url");
					vo.setMsgBody(url);
				}

				//视频消息
				case CustomerServiceChat.IMVideoFileElem -> {
					String url = msgContent.getString("VideoUrl");
					vo.setMsgBody(url);
				}
			}
			list.add(vo);
		}
		ExcelUtil.autoExport(response, "客服聊天记录", list);
	}

	public static String getMsgTypeName(String msgType) {
		if (msgType == null) {
			return null;
		}
		//0、待审核 1、已通过 2、未通过
		return switch (msgType) {
			case CustomerServiceChat.TIMTextElem -> "文本消息";
			case CustomerServiceChat.TIMLocationElem -> "位置消息";
			case CustomerServiceChat.TIMFaceElem -> "表情消息";
			case CustomerServiceChat.TIMCustomElem -> "自定义消息";
			case CustomerServiceChat.TIMSoundElem -> "语音消息";
			case CustomerServiceChat.TIMImageElem -> "图像消息";
			case CustomerServiceChat.TIMFileElem -> "文件消息";
			case CustomerServiceChat.IMVideoFileElem -> "视频消息";
			default -> "未知消息";
		};
	}

}

