package com.hw.common.core.entity.common;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @Description 客服聊天记录
 * @PackageName com.hw.core.entity.system;
 * @Classname CustomerServiceChat
 * @Author hewen
 * @Date 2023-12-21 05:12 
 */
@Data
@TableName("t_customer_service_chat")
public class CustomerServiceChat implements Serializable {

	private static final long serialVersionUID = 7428741708714794090L;

	/**
	 * 文本消息
	 */
	public static final String TIMTextElem = "TIMTextElem";

	/**
	 * 位置消息
	 */
	public static final String TIMLocationElem = "TIMLocationElem";

	/**
	 * 表情消息
	 */
	public static final String TIMFaceElem = "TIMFaceElem";

	/**
	 * 自定义消息
	 */
	public static final String TIMCustomElem = "TIMCustomElem";

	/**
	 * 语音消息
	 */
	public static final String TIMSoundElem = "TIMSoundElem";

	/**
	 * 图像消息
	 */
	public static final String TIMImageElem = "TIMImageElem";

	/**
	 * 文件消息
	 */
	public static final String TIMFileElem = "TIMFileElem";

	/**
	 * 视频消息
	 */
	public static final String IMVideoFileElem = "TIMVideoFileElem";

	/**
	 * id
	 */
	@TableId(value = "id", type = IdType.AUTO)
	private Long id;

	/**
	 * ip地址
	 */
	@JSONField(name = "ClientIP")
	@TableField("client_ip")
	private String clientIp;

	/**
	 * 消息发送方 UserID
	 */
	@JSONField(name = "From_Account")
	@TableField("from_account")
	private String fromAccount;

	/**
	 * 消息接收方 UserID
	 */
	@JSONField(name = "To_Account")
	@TableField("to_account")
	private String toAccount;

	/**
	 * 用户姓名
	 */
	@TableField("user_name")
	private String userName;

	/**
	 * 用户账号
	 */
	@TableField("user_account")
	private String userAccount;

	/**
	 * 消息体json字符串
	 */
	@JSONField(name = "MsgBody")
	@TableField("msg_body")
	private String msgBody;

	/**
	 * 消息类型
	 */
	@TableField("msg_type")
	private String msgType;

	/**
	 * 消息序列号
	 */
	@JSONField(name = "MsgSeq")
	@TableField("msg_seq")
	private String msgSeq;

	/**
	 * 消息随机数
	 */
	@JSONField(name = "MsgRandom")
	@TableField("msg_random")
	private String msgRandom;

	/**
	 * 消息来自平台
	 */
	@JSONField(name = "MsgFromPlatform")
	@TableField("msg_from_platform")
	private String msgFromPlatform;

	/**
	 * 消息的秒级时间戳
	 */
	@JSONField(name = "MsgTimestamp")
	@TableField("msg_timestamp")
	private String msgTimestamp;

	@TableField("create_time")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date createTime;

}
