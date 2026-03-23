package com.hw.supere.entity;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * @Description 描述
 * @PackageName com.hw.supere.entity
 * @Classname Order
 * @Author hewen
 * @Date 2026/3/22 16:35
 */
@Data
public class Order implements Serializable {

	@Serial
	private static final long serialVersionUID = -3005752927967021605L;

	private Long id;

	private String orderNo;

	private String userId;

	private String productId;

	private Integer count;

	private Double amount;

	private int status;

	// 订单创建时间
	private Date createTime;

	// 订单支付时间
	private Date payTime;

	// 订单完成时间
	private Date finishTime;

	// 订单取消时间
	private Date cancelTime;

	// 订单关闭时间
	private Date closeTime;

	// 订单退款时间
	private Date refundTime;

	// 订单取消原因
	private Date cancelReason;

	// 订单关闭原因
	private String closeReason;

	// 订单退款原因
	private String refundReason;

	// 订单备注
	private String remark;

	// 订单支付渠道
	private String payChannel;

	// 订单支付类型
	private String payType;

	// 订单支付流水号
	private String paySerialNo;

	// 订单支付金额
	private Double payAmount;

	//库存id
	private Long skuId;

	//库存数量
	private int quantity;

}
