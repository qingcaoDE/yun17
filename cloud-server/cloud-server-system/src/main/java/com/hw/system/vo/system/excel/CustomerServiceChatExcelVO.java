package com.hw.system.vo.system.excel;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @Description 客服聊天记录导出vo
 * @PackageName com.hw.system.vo.system.excel
 * @Classname CustomerServiceChatExcelVO
 * @Author hewen
 * @Date 2024/1/18 15:35
 */
@Data
@ExcelIgnoreUnannotated
public class CustomerServiceChatExcelVO implements Serializable {

	private static final long serialVersionUID = 987569773355248480L;

	/**
	 * id
	 */
	private Long id;

	/**
	 * ip地址
	 */
	@ExcelProperty("ip地址")
	private String clientIp;

	/**
	 * 消息发送方 UserID
	 */
	@ColumnWidth(20)
	@ExcelProperty("消息发送方")
	private String fromAccount;

	/**
	 * 消息接收方 UserID
	 */
	@ColumnWidth(20)
	@ExcelProperty("消息接收方")
	private String toAccount;

	/**
	 * 用户姓名
	 */
	@ExcelProperty("用户姓名")
	private String userName;

	/**
	 * 用户账号
	 */
	private String userAccount;

	/**
	 * 消息类型
	 */
	@ExcelProperty("消息类型")
	private String msgType;

	/**
	 * 创建时间
	 */
	@ColumnWidth(17)
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat("yyyy-MM-dd HH:mm:ss")
	@ExcelProperty("消息时间")
	private Date createTime;

	/**
	 * 消息体json字符串
	 */
	@ExcelProperty("消息体")
	@ColumnWidth(50)
	private String msgBody;

	/**
	 * 消息序列号
	 */
	private String msgSeq;

	/**
	 * 消息随机数
	 */
	private String msgRandom;

	/**
	 * 消息来自平台
	 */
	private String msgFromPlatform;

	/**
	 * 消息的秒级时间戳
	 */
	private String msgTimestamp;

}
