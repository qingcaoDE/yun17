package com.hw.common.core.entity.common;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;


/**
 * 损耗记录表(LossRecord)表实体类
 *
 * @author caineng
 * @since 2022-07-27 17:48:50
 */
@Data
@TableName("t_loss_record")
public class LossRecord implements Serializable {

    private static final long serialVersionUID = -15L;

    // 0:不可用，1：可用，2：删除
    public static final int STATUS_OK = 1;

    public static final int STATUS_DEL = 2;

    public static final int PAY_STATUS_DEF = 0;

    public static final int PAY_STATUS_SUCCESS = 1;


    public static final int FREE_STATUS_NO = 0;
    public static final int FREE_STATUS_YES = 1;

    public static final int ORDER_TYPE_RETURN = 1;
    public static final int ORDER_TYPE_CHANGE = 2;

    /**
     * 是否有配件  1 有配件 2 没有配件
     */
    public static final int  HAS_PARTS_YES = 1;
    public static final int  HAS_PARTS_NO = 2;


    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    //用户主键
    @TableField(value = "user_pk")
    private Long userPk;

    //用户订单主键
    @TableField(value = "order_pk")
    private Long orderPk;

    //商户id
    @TableField(value = "merchants_pk")
    private Long merchantsPk;

    /**
     * 支付流水号
     */
    @TableField(value = "trade_no")
    private String tradeNo;

    //车辆id
    @TableField(value = "device_pk")
    private Long devicePk;

    //损耗费用
    @TableField(value = "loss_money")
    private Long lossMoney;

    //抵用费用
    @TableField(value = "deduction_money")
    private Long deductionMoney;

    //支付费用
    @TableField(value = "pay_money")
    private Long payMoney;

    //状态
    @TableField(value = "status")
    private Integer status;

    //支付状态
    @TableField(value = "pay_status")
    private Integer payStatus;

    //创建时间
    @TableField(value = "pay_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date payTime;

    //创建时间
    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    //创建人
    @TableField(value = "create_user")
    private Long createUser;

    //修改时间
    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    //修改人
    @TableField(value = "update_user")
    private Long updateUser;

    @TableField(value = "pay_type")
    private Integer payType;

    @TableField(value = "return_pk")
    private Long returnPk;

    @TableField(value = "trade_time_out")
    private Date tradeTimeOut;

    @TableField(value = "user_coupon_pk")
    private Long userCouponPk;

    @TableField(value = "deduction_amount")
    private Long deductionAmount;

    @TableField(value = "original_pay_amount")
    private Long originalPayAmount;


    @TableField("free_status")
    private Integer freeStatus;

    /**
     * 换车申请id
     */
    @TableField("change_pk")
    private Long changePk;

    /**
     * 欠费类型  1 还车类型 2 换车类型
     */
    @TableField("order_type")
    private Integer orderType;

    /**
     * 是否有配件  1 有配件 2 没有配件
     */
    @TableField("has_parts")
    private Integer hasParts;
}

