package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 退款
 */
@Data
@TableName("t_user_refund")
public class UserRefund implements Serializable {

	//1 押金
	public static final int ITEM_DEPOSIT = 1;

	//2 支付租金
	public static final int ITEM_INSTALMENT = 2;

	//3 超时未绑定
	public static final int ITEM_ALL = 3;

	//4 配件/骑手装备
	public static final int ITEM_SHOP = 4;

	//发送状态 0 未发生
	public static final int SENDSTATUS_DEF = 0;

	//发送状态 1发送
	public static final int SENDSTATUS_SUCCESS = 1;

	//发送状态 2 发送失败
	public static final int SENDSTATUS_FAIL = 2;

	//支付渠道  0、支付宝，WX
	public static final int SUB_TYPE_PAY = 0;

	//支付渠道  1、合同
	public static final int SUB_TYPE_ALI_CONTRACT = 1;

	//支付渠道  2、代扣
	public static final int SUB_TYPE_PENETRATE = 2;

	//退款状态 0 默认
	public static final int REFUNDSTATUS_DEF = 0;

	//退款状态 1 退款成功
	public static final int REFUNDSTATUS_SUCCESS = 1;

	//退款状态 2 退款失败
	public static final int REFUNDSTATUS_FAIL = 2;

	private static final long serialVersionUID = 4385362060442996310L;

	@TableId(value = "refund_id", type = IdType.AUTO)
	private Long refundId;

	/**
	 * 支付请求流水号
	 */
	@TableField(value = "trade_no")
	private String tradeNo;

	/**
	 * 退款流水号
	 */
	@TableField(value = "refund_no")
	private String refundNo;

	/**
	 * 支付金额 分
	 */
	@TableField(value = "pay_money")
	private Long payMoney;

	/**
	 * 退款金额 分
	 */
	@TableField(value = "refund_money")
	private Long refundMoney;

	/**
	 * 项目类型 1、押金 2、支付租金 3、超时未绑定 4、配件/骑手装备
	 */
	@TableField(value = "item_type")
	private Integer itemType;

	/**
	 * 支付渠道  0、支付宝，WX 1、合同 2、代扣
	 */
	@TableField(value = "sub_type")
	private Integer subType;

	/**
	 * 支付方式 1、支付宝 2、微信
	 */
	@TableField(value = "pay_type")
	private Integer payType;

	/**
	 * 退款状态 0 默认 1 退款成功 2 退款失败
	 */
	@TableField(value = "refund_status")
	private Integer refundStatus;

	/**
	 * 发送状态 0 未发生 1发送 2 发送失败
	 */
	@TableField(value = "send_status")
	private Integer sendStatus;

	/**
	 * 关联表ID
	 */
	@TableField(value = "relevance_id")
	private Long relevanceId;

	/**
	 * 信息
	 */
	@TableField(value = "msg")
	private String msg;

	@TableField(value = "create_time")
	private Date createTime;

	@TableField(value = "update_time")
	private Date updateTime;

	/**
	 * 用户id
	 */
	@TableField(value = "user_pk")
	private Long userPk;

	/**
	 * 商户id
	 */
	@TableField(value = "merchants_pk")
	private Long merchantsPk;

	/**
	 * 订单编号
	 */
	@TableField(value = "user_order_pk")
	private Long userOrderPk;

}

