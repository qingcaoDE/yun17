package com.hw.system.req.system;

import com.hw.common.core.req.PageReq;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Description 客服聊天记录主列表req
 * @PackageName com.hw.system.req.system
 * @Classname CustomerServiceChatListReq
 * @Author hewen
 * @Date 2024/1/18 14:27
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class CustomerServiceChatListReq extends PageReq {

	private static final long serialVersionUID = 6662514306157452997L;

	/**
	 * 用户姓名
	 */
	private String userName;

	/**
	 * 用户账号
	 */
	private String userAccount;

	/**
	 * 最后会话时间 开始点
	 */
	private String startTime;

	/**
	 * 最后会话时间 结束点
	 */
	private String endTime;

}
