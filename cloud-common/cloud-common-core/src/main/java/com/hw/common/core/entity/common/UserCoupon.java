package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
@TableName("t_user_coupon")
public class UserCoupon {

    public static final int TYPE_MONEY = Coupon.TYPE_MONEY;
    public static final int TYPE_TIME = Coupon.TYPE_TIME;
    public static final int TYPE_RENT = Coupon.TYPE_RENT;

    public static final int UNIT_TYPE_MONEY = Coupon.UNIT_TYPE_MONEY;
    public static final int UNIT_TYPE_DAY = Coupon.UNIT_TYPE_DAY;

    public static final int OPEN_MINIMUM_CLOSE = Coupon.OPEN_MINIMUM_CLOSE;
    public static final int OPEN_MINIMUM_OPEN = Coupon.OPEN_MINIMUM_OPEN;


    public static final int USE_SCOPE_ALL = Coupon.USE_SCOPE_ALL;
    public static final int USE_SCOPE_RENT = Coupon.USE_SCOPE_RENT;
    public static final int USE_SCOPE_BUY = Coupon.USE_SCOPE_BUY;

    public static final int USE_SCOPE_BATTERY_RENT = Coupon.USE_SCOPE_BATTERY_RENT;


    public static final int READ_NO = 0;

    public static final int READ_YES = 1;


    public static final int RECEIVE_STATUS_NO = 0;
    public static final int RECEIVE_STATUS_YES = 1;

    public static final int STATUS_DEF = 0;
    public static final int STATUS_USE = 1;
    public static final int STATUS_TIME_OUT = 2;
    public static final int STATUS_LOCK = 3;

    public static final int DEL_DEF = 0;
    public static final int DEL_DEL = 1;

    @TableId(value = "user_coupon_pk", type = IdType.AUTO)
    private Long userCouponPk;

    @TableField(value = "user_pk")
    private Long userPk;

    @TableField(value = "coupon_pk")
    private Long couponPk;

    @TableField(value = "merchants_pk")
    private Long merchantsPk;

    //优惠券名称
    @TableField(value = "coupon_name")
    private String couponName;

    /**
     * 当用户选择的套餐类型是长租或分期购时（这两种有代扣），该优惠券项不显示
     * <p>
     * 当用户选择的套餐类型是短租或全款购时，该优惠券项显示。
     * 优惠券不可抵扣手续费和押金，仅可用于抵扣租金、购车费用和商户服务费。
     * 若优惠券有设置门槛，则是看租金，购车费用和商户服务费等费用总计是否满足门槛费用，
     * 有则可以选择优惠券，没有则不能选择。
     * 1 代金券 2抵时券 3抵租券
     */
    @TableField(value = "type")
    private Integer type;
    /**
     * 抵用单位 1 金钱 2 时间
     */
    @TableField(value = "unit_type")
    private Integer unitType;
    /**
     * 抵用数量 金钱单位 分  时间 天
     */
    @TableField(value = "deduction_amount")
    private Long deductionAmount;

    /**
     * 有效期时间
     */
    @TableField(value = "invalid_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date invalidTime;

    /**
     * 最低门槛
     */
    @TableField(value = "minimum_charge_amount")
    private Long minimumChargeAmount;

    /**
     * 使用时间
     */
    @TableField(value = "use_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date useTime;

    /**
     * 使用状态 0 未使用 1 使用 2 过期 3 lock
     */
    @TableField(value = "status")
    private Integer status;

    /**
     * 领取状态 0 未领取 1 领取
     */
    @TableField(value = "receive_status")
    private Integer receiveStatus;

    /**
     * 0 默认 1 删除
     */
    @TableField(value = "is_del")
    private Integer isDel;

    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    /**
     * 0 全部通用 1租车 抵扣 2 买车抵扣
     */
    @TableField(value = "use_scope")
    private Integer useScope;

    @TableField(exist = false)
    private String merchantsName;

    @TableField(value = "remarks")
    private String remarks;

    @TableField(value = "read_status")
    private Integer readStatus;

    /**
     * 使用类型 1 车辆 2 电池
     */
    @TableField(value = "use_type")
    private Integer useType;


    @TableField(value = "battery_brand_id")
    private Long batteryBrandId;
    /**
     * 发送优惠券人员
     */
    @TableField("operator_pk")
    private Long operatorPk;
}
