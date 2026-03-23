package com.hw.system.configure.tencent.im;

import cn.hutool.core.util.RandomUtil;
import com.alibaba.fastjson2.JSONObject;
import com.hw.common.core.utils.bean.StringUtils;
import com.hw.system.util.common.OkHttpUtil;
import com.hw.system.util.tencent.im.TencentCloudImApiConstant;
import com.hw.system.util.tencent.im.TencentCloudImConstant;
import com.hw.common.redis.service.RedisService;
import com.tencentyun.TLSSigAPIv2;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @Description 腾讯云im服务
 * @PackageName com.hw.core.utils.tencent.im
 * @Classname TencentCloudImUtil
 * @Author hewen
 * @Date 2023/12/19 11:44
 */
@Slf4j
@Component
public class TencentCloudImService {

	private static final String HTTPS_URL_PREFIX = "https://console.tim.qq.com/";

	private static final String REDIS_IM_USER_SIG = "silence:im_user_sig:";

	/**
	 * 创建应用时即时通信 IM 控制台分配的 SDKAppID
	 */
	@Value("${im.sdkAppId:#{null}}")
	private Long sdkAppId;

	/**
	 * 秘钥
	 */
	@Value("${im.secretKey:#{null}}")
	private String secretKey;

	/**
	 * 必须为 App 管理员账号
	 */
	@Value("${im.identifier:#{null}}")
	private String identifier;

	@Autowired
	private RedisService service;

	/**
	 * 获取腾讯云用户签名
	 */
	public String getTxCloudUserSig() {
		Object o = service.get(REDIS_IM_USER_SIG + identifier);
		String userSig;
		if (o == null) {
			TLSSigAPIv2 tlsSigApi = new TLSSigAPIv2(sdkAppId, secretKey);
			userSig = tlsSigApi.genUserSig(identifier, 86400);
			service.set(REDIS_IM_USER_SIG + identifier, userSig, 86400L);
		} else {
			userSig = o.toString();
		}
		return userSig;
	}

	/**
	 * 获取腾讯im请求路径
	 */
	private String getHttpsUrl(String imServiceApi, Integer random) {
		return String.format("%s%s?sdkappid=%s&identifier=%s&usersig=%s&random=%s&contenttype=json",
				HTTPS_URL_PREFIX, imServiceApi, sdkAppId, identifier, this.getTxCloudUserSig(), random);
	}

	/**
	 * 导入单个账号
	 * @param userId 用户id
	 */
	public void accountImport(String userId) {
		accountImport(userId, null);
	}

	public void accountImport(String userId, String userName) {
		accountImport(userId, userName, null);
	}

	public void accountImport(String userId, String userName, String faceUrl) {
		Integer random = RandomUtil.randomInt(0, 999999999);
		String httpsUrl = getHttpsUrl(TencentCloudImApiConstant.AccountManage.ACCOUNT_IMPORT, random);
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("Identifier", userId);
		if (StringUtils.isNotEmpty(userName)) {
			jsonObject.put("Nick", userName);
		}
		if (StringUtils.isNotEmpty(faceUrl)) {
			jsonObject.put("FaceUrl", faceUrl);
		}
		log.info("腾讯云im导入单个账号，请求参数：{}", jsonObject.toString());
		String result = OkHttpUtil.post(httpsUrl, jsonObject);
		log.info("腾讯云im导入单个账号，返回结果：{}", result);
	}

	/**
	 * 导入多个账号
	 * @param userIds 用户id集合
	 */
	public void multiAccountImport(List<String> userIds) {
		Integer random = RandomUtil.randomInt(0, 999999999);
		String httpsUrl = getHttpsUrl(TencentCloudImApiConstant.AccountManage.MULTI_ACCOUNT_IMPORT, random);
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("Accounts", userIds);
		log.info("腾讯云im导入多个账号，请求参数：{}", jsonObject.toString());
		String result = OkHttpUtil.post(httpsUrl, jsonObject);
		log.info("腾讯云im导入单个账户，返回结果：{}", result);
	}

	/**
	 * 删除账号
	 * @param userIds 用户id集合
	 */
	public void accountDelete(List<String> userIds) {
		Integer random = RandomUtil.randomInt(0, 999999999);
		String httpsUrl = getHttpsUrl(TencentCloudImApiConstant.AccountManage.ACCOUNT_DELETE, random);
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("DeleteItem", getUserIdJsonList(userIds));
		log.info("腾讯云im删除账号，请求参数：{}", jsonObject.toString());
		String result = OkHttpUtil.post(httpsUrl, jsonObject);
		log.info("腾讯云im删除账户，返回结果：{}", result);
	}

	/**
	 * 查询账号是否已经导入im
	 * @param userIds 用户id集合
	 */
	public String accountCheck(List<String> userIds) {
		Integer random = RandomUtil.randomInt(0, 999999999);
		String httpsUrl = getHttpsUrl(TencentCloudImApiConstant.AccountManage.ACCOUNT_CHECK, random);
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("CheckItem", getUserIdJsonList(userIds));
		log.info("腾讯云im查询账号，请求参数：{}", jsonObject.toString());
		String result = OkHttpUtil.post(httpsUrl, jsonObject);
		log.info("腾讯云im查询账号，返回结果：{}", result);
		return result;
	}

	private List<JSONObject> getUserIdJsonList(List<String> userIds) {
		return userIds.stream().map(v -> {
			JSONObject userIdJson = new JSONObject();
			userIdJson.put("UserID", v);
			return userIdJson;
		}).collect(Collectors.toList());
	}

	/**
	 * 单发单聊消息
	 * @param syncOtherMachine 是否同步消息到发送方（1-同步，2-不同步）
	 * @param fromUserId 发送方用户id
	 * @param toUserId 接收方用户id
	 * @param msgType 消息对象类型
	 * @param msgContent 消息内容
	 */
	public String sendMsg(Integer syncOtherMachine, String fromUserId, String toUserId, String msgType, String msgContent) {
		Integer random = RandomUtil.randomInt(0, 999999999);
		String httpsUrl = getHttpsUrl(TencentCloudImApiConstant.SingleChatManage.SEND_MSG, random);
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("SyncOtherMachine", syncOtherMachine);
		if (StringUtils.isNotEmpty(fromUserId)) {
			// 发送方不为空表示指定发送用户，为空表示为管理员发送消息
			jsonObject.put("From_Account", fromUserId);
		}
		jsonObject.put("To_Account", toUserId);
		jsonObject.put("MsgRandom", random);
		List<JSONObject> msgBody = getMsgBody(msgType, msgContent);
		jsonObject.put("MsgBody", msgBody);
		log.info("腾讯云im单发单聊消息，请求参数：{}", jsonObject.toString());
		String result = OkHttpUtil.post(httpsUrl, jsonObject);
		log.info("腾讯云im单发单聊消息，返回结果：{}", result);
		return result;
	}

	/**
	 * 批量发单聊消息
	 * @param syncOtherMachine 是否同步消息到发送方（1-同步，2-不同步）
	 * @param fromUserId 发送方用户id
	 * @param toUserIds 接收方用户id集合
	 * @param msgType 消息对象类型
	 * @param msgContent 消息内容
	 */
	public String batchSendMsg(Integer syncOtherMachine, String fromUserId, List<String> toUserIds, String msgType, String msgContent) {
		Integer random = RandomUtil.randomInt(0, 999999999);
		String httpsUrl = getHttpsUrl(TencentCloudImApiConstant.SingleChatManage.BATCH_SEND_MSG, random);
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("SyncOtherMachine", syncOtherMachine);
		if (StringUtils.isNotEmpty(fromUserId)) {
			// 发送方不为空表示指定发送用户，为空表示为管理员发送消息
			jsonObject.put("From_Account", fromUserId);
		}
		jsonObject.put("To_Account", toUserIds);
		jsonObject.put("MsgRandom", random);
		List<JSONObject> msgBody = getMsgBody(msgType, msgContent);
		jsonObject.put("MsgBody", msgBody);
		log.info("腾讯云im批量发单聊消息，请求参数：{}", jsonObject.toString());
		String result = OkHttpUtil.post(httpsUrl, jsonObject);
		log.info("腾讯云im批量发单聊消息，返回结果：{}", result);
		return result;
	}

	/**
	 * 拼接发送消息内容
	 * @param msgType 消息类型
	 * @param msgContent 发送消息内容
	 * @return 消息内容
	 */
	private List<JSONObject> getMsgBody(String msgType, String msgContent) {
		List<JSONObject> msgBody = new ArrayList<>();
		if (msgType.equals(TencentCloudImConstant.TIM_TEXT_ELEM)) {
			// 文本类型
			JSONObject msgBodyJson = new JSONObject();
			msgBodyJson.put("MsgType", msgType);
			JSONObject msgContentObj = new JSONObject();
			msgContentObj.put("Text", msgContent);
			msgBodyJson.put("MsgContent", msgContentObj);
			msgBody.add(msgBodyJson);
		}
		return msgBody;
	}

	/**
	 * @Description 获取历史消息
	 * @Date 2023/12/21 11:31
	 * @param msgTime 需要下载的消息记录的时间段，2015120121表示获取2015年12月1日21:00 - 21:59的消息的下载地址。该字段需精确到小时。每次请求只能获取某天某小时的所有单发或群组消息记录
	 * @Return java.lang.String
	 * @Throws
	 * @Author hewen
	 */
	public String getHistory(String msgTime) {
		Integer random = RandomUtil.randomInt(0, 999999999);
		String httpsUrl = getHttpsUrl(TencentCloudImApiConstant.OperationManage.GET_HISTORY, random);
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("ChatType", "C2C");
		jsonObject.put("MsgTime", msgTime);
		String result = OkHttpUtil.post(httpsUrl, jsonObject);
		log.info("获取历史消息,参数：MsgTime：{}，random：{}，结果：{}", msgTime, random, JSONObject.parseObject(result));
		return result;
	}

	/**
	 * @Description 资料管理 拉取资料
	 * @Date 2024/1/12 16:22
	 * @param account
	 * @Return java.lang.String
	 * @Throws
	 * @Author hewen
	 */
	public String portraitGet(Set<String> account) {
		Integer random = RandomUtil.randomInt(0, 999999999);
		String httpsUrl = getHttpsUrl(TencentCloudImApiConstant.PortraitManage.PORTRAIT_GET, random);
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("To_Account", account);
		jsonObject.put("TagList", Collections.singletonList("Tag_Profile_IM_Nick"));
		String result = OkHttpUtil.post(httpsUrl, jsonObject);
		log.info("获取资料管理拉取资料,参数：MsgTime：{}，random：{}，结果：{}", account, random, JSONObject.parseObject(result));
		return result;
	}

	/**
	 * 查询单聊消息
	 * @param fromUserId 发送方用户id
	 * @param toUserId 接收方用户id
	 * @param maxCnt 查询条数
	 * @param startTime 起始时间（单位：秒）
	 * @param endTime 结束时间（单位：秒）
	 * @param lastMsgKey 最后一条消息的 MsgKey
	 * @return 单聊消息列表
	 */
	public String adminGetRoamMsg(String fromUserId, String toUserId, Integer maxCnt, Long startTime, Long endTime, String lastMsgKey) {
		Integer random = RandomUtil.randomInt(0, 999999999);
		String httpsUrl = getHttpsUrl(TencentCloudImApiConstant.SingleChatManage.ADMIN_GET_ROAM_MSG, random);
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("From_Account", fromUserId);
		jsonObject.put("To_Account", toUserId);
		jsonObject.put("MaxCnt", maxCnt);
		jsonObject.put("MinTime", startTime);
		jsonObject.put("MaxTime", endTime);
		if (StringUtils.isNotEmpty(lastMsgKey)) {
			jsonObject.put("LastMsgKey", lastMsgKey);
		}
		log.info("腾讯云im查询单聊消息，请求参数：{}", jsonObject.toString());
		String result = OkHttpUtil.post(httpsUrl, jsonObject);
		log.info("腾讯云im查询单聊消息，返回结果：{}", result);
		return result;
	}

	/**
	 * 撤回单聊消息
	 * @param fromUserId 发送方用户id
	 * @param toUserId 接收方用户id
	 * @param msgKey MsgKey
	 */
	public void adminMsgWithDraw(String fromUserId, String toUserId, String msgKey) {
		Integer random = RandomUtil.randomInt(0, 999999999);
		String httpsUrl = getHttpsUrl(TencentCloudImApiConstant.SingleChatManage.ADMIN_MSG_WITH_DRAW, random);
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("From_Account", fromUserId);
		jsonObject.put("To_Account", toUserId);
		jsonObject.put("MsgKey", msgKey);
		log.info("腾讯云im撤回单聊消息，请求参数：{}", jsonObject.toString());
		String result = OkHttpUtil.post(httpsUrl, jsonObject);
		log.info("腾讯云im撤回单聊消息，返回结果：{}", result);
	}

	/**
	 * 设置单聊消息已读
	 * @param reportUserId 读取消息的用户
	 * @param peerUserId 发送消息的用户
	 */
	public void adminSetMsgRead(String reportUserId, String peerUserId) {
		Integer random = RandomUtil.randomInt(0, 999999999);
		String httpsUrl = getHttpsUrl(TencentCloudImApiConstant.SingleChatManage.ADMIN_SET_MSG_READ, random);
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("Report_Account", reportUserId);
		jsonObject.put("Peer_Account", peerUserId);
		log.info("腾讯云im设置单聊消息已读，请求参数：{}", jsonObject.toString());
		String result = OkHttpUtil.post(httpsUrl, jsonObject);
		log.info("腾讯云im设置单聊消息已读，返回结果：{}", result);
	}

}
