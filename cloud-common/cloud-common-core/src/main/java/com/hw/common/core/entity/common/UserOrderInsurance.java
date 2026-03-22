package com.hw.common.core.entity.common;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.util.Date;


/**
 * 订单服务(UserOrderInsurance)
 *
 * @author caineng
 * @since 2022-06-02 16:28:23
 */
@Data
@TableName("t_user_order_insurance")
public class UserOrderInsurance {

    private static final long serialVersionUID = -15L;

    public static final int STATUS_OK = 1;
    public static final int STATUS_DEL = 2;

    //状态 0、默认 2、支付成功 3、超时 4、关闭
    public static final Integer USE_STATUS_DEF = UserOrder.ORDER_STATUS_DEF;
    public static final Integer ORDER_STATUS_PAY_SUCCESS = UserOrder.ORDER_STATUS_PAY_SUCCESS;
    public static final Integer ORDER_STATUS_PAY_TIMEOUT = UserOrder.ORDER_STATUS_PAY_TIMEOUT;
    public static final Integer ORDER_STATUS_PAY_CLOSE = UserOrder.ORDER_STATUS_PAY_CLOSE;
    public static final Integer ORDER_STATUS_DEF = UserOrder.ORDER_STATUS_DEF;
    public static final Integer ORDER_STATUS_TIMEOUT = 6;
    public static final Integer ORDER_STATUS_VALID = 5;

    //0、首次购买服务 1、代表多次购买服务 2、触发代扣服务
    public static final int ORDER_TYPE_RECHARGE = 1;
    public static final int ORDER_TYPE_PACKAGE = 0;
    public static final int ORDER_TYPE_TRIGGER = 2;
    //服务状态 0、未支付 1、有效 2、失效
    public static final int SERVICE_STATUS_NOT_PAY = 0;
    public static final int SERVICE_STATUS_VALID = 1;
    public static final int SERVICE_STATUS_INVALID = 2;

    //是否周期循环服务 1、是
    public static final Integer CYCLIC_CYCLE_YES = PlatformService.CYCLIC_CYCLE_YES;

    //是否周期循环服务 0、否
    public static final Integer CYCLIC_CYCLE_NO = PlatformService.CYCLIC_CYCLE_NO;

    //未取消
    public static final int CANCEL_PENETRATE_STATUS_NO = 0;

    //取消
    public static final int CANCEL_PENETRATE_STATUS_YES = 1;

    public static final String PENETRATE_STATUS_STATUS_DEF = "DEFAULT";
    public static final String PENETRATE_STATUS_STATUS_CANCEL = "CANCEL";
    public static final String PENETRATE_STATUS_STATUS_SUCCESS = "SUCCESS";


    public static final int SENDPENETRATESTATUS_NO = 0;

    public static final int SENDPENETRATESTATUS_YES = 1;


    @TableId(type = IdType.AUTO, value = "order_insurance_pk")
    private Long orderInsurancePk;

    /**
     * 订单id
     */
    @TableField(value = "order_pk")
    private Long orderPk;

    /**
     * t_platform_service id
     */
    @TableField(value = "insurance_pk")
    private Long insurancePk;

    /**
     * 服务名称
     */
    @TableField(value = "info")
    private String info;

    /**
     * 金额
     */
    @TableField(value = "amount")
    private Long amount;

    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @JsonIgnore
    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    /**
     * 到期时间
     */
    @TableField(value = "invalid_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date invalidTime;

    /**
     * 商户id
     */
    @TableField(value = "merchants_pk")
    private Long merchantsPk;

    /**
     * 支付方式 1、支付宝 2、微信
     */
    @TableField(value = "pay_type")
    private Integer payType;

    /**
     * 状态 0、默认 2、支付成功 3、超时 4、关闭
     */
    @TableField(value = "order_status")
    private Integer orderStatus;

    /**
     * 交易流水号
     */
    @TableField(value = "trade_no")
    private String tradeNo;

    /**
     * 用户id
     */
    @TableField(value = "user_pk")
    private Long userPk;

    /**
     * 0、首次购买服务 1、代表多次购买服务 2、触发代扣服务
     */
    @TableField(value = "order_type")
    private Integer orderType;

    /**
     * 车辆编号
     */
    @TableField(exist = false)
    private String deviceSn;

    /**
     * 0 未支付 1 有效 2 失效
     */
    @TableField(exist = false)
    private Integer serviceStatus;

    /**
     * 保障时长 单位  1 t天 2 月 3 年
     */
    @TableField(exist = false)
    private Integer validityInsuranceTimeUnit;

    /**
     * 有效时长
     */
    @TableField(exist = false)
    private Integer validityTimeCount;

    /**
     * 用户名称
     */
    @TableField(exist = false)
    private String userName;

    /**
     * 用户手机号
     */
    @TableField(exist = false)
    private String userPhone;

    /**
     * 用户手机号
     */
    @TableField(exist = false)
    private String surplusDay;

    /**
     * 订单类型 1 车辆 2 电池
     */
    @TableField(exist = false)
    private Integer useType;

    /**
     * 用户手机号
     */
    @TableField(exist = false)
    private String batteryName;

    /**
     * 用户优惠券
     */
    @TableField(value = "user_coupon_pk")
    private Long userCouponPk;

    /**
     * 抵扣金额
     */
    @TableField(value = "deduction_amount")
    private Long deductionAmount;

    /**
     * 原始金额
     */
    @TableField(value = "original_pay_amount")
    private Long originalPayAmount;

    /**
     * 取消代扣 0 否 1 是
     */
    @TableField(value = "cancel_penetrate_status")
    private Integer cancelPenetrateStatus;

    /**
     * 服务循环 0 否 1 是
     */
    @TableField(value = "cyclic_cycle")
    private Integer cyclicCycle;

    /**
     * 支付时间
     */
    @TableField(value = "pay_time")
    private Date payTime;

    /**
     * 开始时间
     */
    @TableField(value = "start_time")
    private Date startTime;

    /**
     * 结束时间
     */
    @TableField(value = "end_time")
    private Date endTime;

    /**
     * 代扣状态
     */
    @TableField(value = "penetrate_status")
    private String penetrateStatus;

    /**
     * 发送代扣请求 0未发生 1 发送
     */
    @TableField(value = "send_penetrate_status")
    private Integer sendPenetrateStatus;

    /**
     * 父节点 为空时代表首次购买 有值时代表多次购买且id为上次购买的订单服务id
     */
    @TableField(value = "parent_node")
    private Long parentNode;

    /**
     * 父节点
     */
    @TableField(value = "penetrate_id")
    private String penetrateId;

    /**
     * 标记状态 0、未处理 1、已处理
     */
    @TableField(value = "mark_status")
    private Integer markStatus;

}

