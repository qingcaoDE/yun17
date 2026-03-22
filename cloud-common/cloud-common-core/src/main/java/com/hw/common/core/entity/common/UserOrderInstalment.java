package com.hw.common.core.entity.common;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;


/**
 * 分期(UserOrderInstalment)��ʵ����
 *
 * @author caineng
 * @since 2022-06-02 16:30:34
 */
@Data
@TableName("t_user_order_instalment")
public class UserOrderInstalment implements Serializable {

    private static final long serialVersionUID = -15L;

    public static final String PAY_STATUS_DEF = "DEFAULT";
    public static final String PAY_STATUS_CANCEL = "CANCEL";
    public static final String PAY_STATUS_SUCCESS = "SUCCESS";

    public static final int STATUS_OK = 1;
    public static final int STATUS_DEL = 2;


    public static final int TYPE_RENT = 1;
    public static final int TYPE_BUY = 2;


    public static final int SUB_NO = 0;

    public static final int SUB_YES = 1;

    public static final String CONTRACT_PAY_DEF = "DEFAULT";
    public static final String CONTRACT_PAY_TOBE_TRIGGER = "PAY_TOBE_TRIGGER";
    public static final String CONTRACT_PAY_TRIGGERING = "PAY_TRIGGERING";
    public static final String CONTRACT_PAY_BUYER_PAY = "WAIT_BUYER_PAY";
    public static final String CONTRACT_PAY_SYNC_TRADE = "PAY_SYNC_TRADE_SUCCESS";
    public static final String CONTRACT_PAY_CLOSED = "TRADE_CLOSED";
    public static final String CONTRACT_PAY_SUCCESS = "TRADE_SUCCESS";
    public static final String CONTRACT_PAY_FAIL = "PAY_FAIL";
    public static final String CONTRACT_PAY_FINISHED = "TRADE_FINISHED";

    public static final String CONTRACT_PAY_CANCEL = "TRADE_CANCEL";

    public static final String CONTRACT_PAY_RETURN = "TRADE_RETURN";

    public static final String CONTRACT_PAY_REFUNDED = " TRADE_REFUNDED";

    public static final int REFUND_STATUS_DEF = 0;
    public static final int REFUND_STATUS_SUCCESS = 1;
    public static final int REFUND_STATUS_FAIL = 2;
    //发送请求
    public static final int REFUND_STATUS_SEND = 3;
    //error
    public static final int REFUND_STATUS_ERROR = 4;


    public static final int SYNC_NO = 0;

    public static final int SYNC_YES = 1;


    //1 租车 2 电池
    public static final int TYPE_DEVICE = PackageInfo.TYPE_DEVICE;
    public static final int TYPE_BATTERY = PackageInfo.TYPE_BATTERY;

    // 是否 代扣订单
    public static final int PENETRATE_NO = 0;

    public static final int PENETRATE_YES = 1;



    public static final int FREE_STATUS_NO = 0;
    public static final int FREE_STATUS_YES = 1;


    @TableId(value = "instalment_pk", type = IdType.AUTO)
    private Long instalmentPk;

    //使用优惠券
    @TableField(value = "user_coupon_pk")
    private Long userCouponPk;

    //抵扣金额
    @TableField(value = "deduction_amount")
    private Long deductionAmount;

    @TableField(value = "order_pk")
    private Long orderPk;


    @TableField(value = "user_pk")
    private Long userPk;

    //支付日期
    @TableField(value = "pay_date")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date payDate;

    //支付金额
    @TableField(value = "pay_money")
    private Long payMoney;

    //退款金额
    @TableField(value = "refund_amount")
    private Long refundAmount;

    //退款状态 0 默认 1 成功 2 失败
    @TableField(value = "refund_status")
    private Integer refundStatus;

    /**
     * 支付状态 DEFAULT 未支付  CANCEL 取消   SUCCESS 成功
     */
    @TableField(value = "pay_status")
    private String payStatus;

    //支付流水号
    @TableField(value = "trade_no")
    private String tradeNo;

    //合同ID
    @TableField(value = "flow_id")
    private String flowId;

    //合同
    @JsonIgnore
    @TableField(value = "agreement_no")
    private String agreementNo;

    //代扣流水号
    @TableField(value = "out_trade_no")
    private String outTradeNo;

    //退款请求
    @TableField(value = "out_request_no")
    private String outRequestNo;

    //代扣支付状态


    /**
     * PAY_TOBE_TRIGGER  未触发扣款状态
     * PAY_TRIGGERING  准备扣款状态，临时状态
     * WAIT_BUYER_PAY 扣款中状态
     * PAY_SYNC_TRADE_SUCCESS 扣款中状态
     * TRADE_CLOSED  终结态  已退款（发生过退款的场景，例如：扣100，退款10元 变为TRADE_CLOSED。再退款10元 仍然为TRADE_CLOSED）扣款失败并距离预期扣款时间超过365天
     * TRADE_SUCCESS 扣款成功
     * PAY_FAIL  扣款失败
     * TRADE_FINISHED交易终止不允许退款，距离交易成功超过180天，自动变为终结态
     * TRADE_CANCEL 代扣取消，终结态
     */
    @TableField(value = "agreement_pay_status")
    private String agreementPayStatus;

    @JsonIgnore
    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @JsonIgnore
    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    @TableField(value = "pay_date_id")
    private Long payDateId;

    @JsonIgnore
    @TableField(value = "pay_date_time_out")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date payDateTimeOut;

    @JsonIgnore
    @TableField(value = "pay_date_out")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date payDateOut;

    @TableField(value = "merchants_pk")
    private Long merchantsPk;

    /**
     * 1 租车分期 2买车分期
     */
    @TableField(value = "type")
    private Integer type;

    /**
     * 同步
     */
    @TableField(value = "sync")
    private Integer sync;

    /**
     * 周期开始时间
     */
    @TableField(value = "start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date startTime;

    /**
     * 周期结束时间
     */
    @TableField(value = "end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endTime;


    @TableField(value = "trade_time_out")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date tradeTimeOut;

    /**
     * 支付方式
     */
    @TableField(value = "pay_type")
    private Integer payType;

    @TableField(value = "message")
    private String message;

    @TableField(value = "sub")
    private Integer sub;


    @TableField(value = "pay_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date payTime;


    @TableField(value = "original_pay_amount")
    private Long originalPayAmount;

    @TableField(value = "pay_index")
    private String payIndex;


    @TableField(value = "penetrate")
    private Integer penetrate;


    @JsonIgnore
    @TableField(value = "penetrate_id")
    private String penetrateId;


    /**
     * 使用类型 1 车辆 2 电池
     */
    @TableField("use_type")
    private Integer useType;


    @TableField("free_status")
    private Integer freeStatus;

}

