package com.hw.common.core.entity.common;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;


/**
 * 待支付 费用(UserPay)��ʵ����
 *
 * @author caineng
 * @since 2022-08-12 11:48:38
 */
@Data
@TableName("t_user_pay")
public class UserPay implements Serializable {


    //1 租车 2 电池
    public static final int TYPE_DEVICE = PackageInfo.TYPE_DEVICE;
    public static final int TYPE_BATTERY = PackageInfo.TYPE_BATTERY;


    private static final long serialVersionUID = -15L;


    public static final int PAY_STATUS_DEF = 0;
    public static final int PAY_STATUS_SUCCESS = 1;

    public static final int FREE_STATUS_NO = 0;
    public static final int FREE_STATUS_YES = 1;


    /**
     * 1 保留代扣 2 支付宝 穿透协议 穿透扣款
     */
    public static final int WITHHOLD_TYPE_OLD = 1;
    public static final int WITHHOLD_TYPE_NEW = 2;
    public static final int WITHHOLD_TYPE_CHANGE = 3;


    public static final int ORDER_TYPE_RETURN = 1;
    public static final int ORDER_TYPE_CHANGE = 2;


    @TableId(value = "pay_pk", type = IdType.AUTO)
    private Long payPk;


    @TableField(value = "user_pk")
    private Long userPk;


    @TableField(value = "trade_no")
    private String tradeNo;


    /**
     * 支付金额
     */
    @TableField(value = "pay_amount")
    private Long payAmount;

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


    @TableField(value = "pay_time")
    private Date payTime;

    /**
     * 损耗
     */
    @TableField(value = "loss_amount")
    private Long lossAmount;

    /**
     * 逾期
     */
    @TableField(value = "arrears_amount")
    private Long arrearsAmount;

    /**
     * 寻车费
     */
    @TableField(value = "find_amount")
    private Long findAmount;

    @TableField(value = "find_cost_pk")
    private Long findCostPk;


    @TableField(value = "period_amount")
    private Long periodAmount;

    @TableField(value = "period_cost_pk")
    private Long periodCostPk;


    @TableField(value = "loss_pk")
    private Long lossPk;


    @TableField(value = "arrears_pk")
    private Long arrearsPk;


    @TableField(value = "order_pk")
    private Long orderPk;

    @TableField(value = "merchants_pk")
    private Long merchantsPk;


    @TableField(value = "device_pk")
    private Long devicePk;


    @TableField(value = "create_time")
    private Date createTime;


    @TableField(value = "update_time")
    private Date updateTime;


    @TableField(value = "create_user")
    private Long createUser;


    @TableField(value = "update_user")
    private Long updateUser;

    /**
     * 流水号超时时间
     */
    @TableField(value = "trade_time_out")
    private Date tradeTimeOut;


    @TableField(value = "return_pk")
    private Long returnPk;


    @TableField(value = "user_coupon_pk")
    private Long userCouponPk;

    @TableField(value = "deduction_amount")
    private Long deductionAmount;

    @TableField(value = "original_pay_amount")
    private Long originalPayAmount;


    @TableField(value = "order_user_coupon_pk")
    private Long orderUserCouponPk;


    /**
     * 使用类型 1 车辆 2 电池
     */
    @TableField("use_type")
    private Integer useType;


    @TableField(value = "withhold_type")
    private Integer withholdType;


    /**
     * 1 还车类型 2 换车类型
     */
    @TableField(value = "order_type")
    private Integer orderType;


    @TableField(value = "change_pk")
    private Long changePk;


}

