package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("t_order_cost")
public class OrderCost implements Serializable {

    public static final int PAY_STATUS_DEF = 0;

    public static final int PAY_STATUS_SUCCESS = 1;

    public static final int ITEM_TYPE_LOSS = 1;

    public static final int ITEM_TYPE_RENT = 2;

    public static final int ITEM_TYPE_ARREARS = 3;

    public static final int ITEM_TYPE_PERIOD = 4;

    public static final int ITEM_TYPE_FIND = 5;

    private static final long serialVersionUID = -6748312017030828573L;

    public static final int FREE_STATUS_NO = 0;
    public static final int FREE_STATUS_YES = 1;


    @TableId(value = "cost_pk", type = IdType.AUTO)
    private Long costPk;

    @TableField(value = "user_pk")
    private Long userPk;

    @TableField(value = "trade_no")
    private String tradeNo;

    /**
     * 支付金额
     */
    @TableField(value = "pay_amount")
    private Long payAmount;

    @TableField(value = "original_pay_amount")
    private Long originalPayAmount;

    //0 未支付 1支持

    /**
     * 0 未支付 1支付
     */
    @TableField(value = "pay_status")
    private Integer payStatus;

    /**
     * 支付方式
     */
    @TableField(value = "pay_type")
    private Integer payType;

    /**
     * 1 损耗 2 租金 3 逾期 4 分期 5 寻车费
     */
    @TableField(value = "item_type")
    private Integer itemType;

    @TableField(value = "order_pk")
    private Long orderPk;

    @TableField(value = "merchants_pk")
    private Long merchantsPk;

    @TableField(value = "device_pk")
    private Long devicePk;

    @TableField(value = "trade_time_out")
    private Date tradeTimeOut;

    @TableField(value = "return_pk")
    private Long returnPk;

    @TableField(value = "user_coupon_pk")
    private Long userCouponPk;

    @TableField(value = "deduction_amount")
    private Long deductionAmount;

    @TableField(value = "cost_amount")
    private Long costAmount;

    @TableField(value = "coupon_deduction_amount")
    private Long couponDeductionAmount;

    @TableField(value = "create_time")
    private Date createTime;

    @TableField(value = "update_time")
    private Date updateTime;


    @TableField("free_status")
    private Integer freeStatus;


}
