package com.hw.system.service.common;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hw.common.core.entity.common.CustomerServiceChat;
import com.hw.common.core.web.page.TableDataInfo;
import com.hw.system.req.system.CustomerServiceChatListReq;

import jakarta.servlet.http.HttpServletResponse;

/**
 * @Description 客服聊天记录service
 * @PackageName com.hw.system.service.system
 * @Classname CustomerServiceChatService
 * @Author hewen
 * @Date 2023/12/21 17:17
 */
public interface CustomerServiceChatService extends IService<CustomerServiceChat> {

	TableDataInfo<CustomerServiceChat> getList(CustomerServiceChatListReq req);

	TableDataInfo<CustomerServiceChat> getRecord(String userAccount);

	void getRecordExportData(String userAccount, HttpServletResponse response);

}
