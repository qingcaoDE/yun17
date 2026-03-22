package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Administrator
 * @version 1.0.0
 * @Description 套餐
 */
@Data
@TableName("t_package")
public class PackageInfo implements Serializable {

    private static final long serialVersionUID = -15L;

    // 0:不可用，1：可用，2：删除
    public static final int STATUS_NO = 0;
    public static final int STATUS_OK = 1;
    public static final int STATUS_DEL = 2;

    /**
     * 计费模式 先用后付
     */
    public static final int PRICE_MODEL_USE_BUY = 1;

    /**
     * 计费模式 先付后用
     */
    public static final int PRICE_MODEL_BUY_USE = 2;

    //套餐类型  1：长租，2：短租，3：分期购，4：全款购 5、租电池
    /**
     * 长租
     */
    public static final int PACKAGE_TYPE_LONG_RENT = 1;

    /**
     * 短租
     */
    public static final int PACKAGE_TYPE_SMALL_RENT = 2;

    /**
     * 分期购
     */
    public static final int PACKAGE_TYPE_BY_STAGES = 3;

    /**
     * 全款购
     */
    public static final int PACKAGE_TYPE_BUY = 4;

    /**
     * 租电池
     */
    public static final int PACKAGE_TYPE_BATTERY_RENT = 5;

    /**
     * 渠道阿里支付
     */
    public static final int CHANNEL_ALIPAY = 1;

    /**
     * 渠道微信支付
     */
    public static final int CHANNEL_WX = 2;

    public static final int CHANNEL_ALL = 3;


    //1 租车 2 电池
    public static final int TYPE_DEVICE = 1;
    public static final int TYPE_BATTERY = 2;

    //开启分润
    public static final int REWARDTYPE_HAVE = 1;

    /**
     * 1 到账 2 下单
     */
    public static final int TRIGGER_CONDITION_ORDER = 2;
    public static final int TRIGGER_CONDITION_ACCOUNT_ARRIVAL = 1;

    // 限制条件 1仅限平台新用户， 2新老用户可用
    public static final int LIMIT_CONDITION_ONLY_NEW_USER = 1;
    public static final int LIMIT_CONDITION_COMMON = 2;

    /**
     * 使用类型 2、电池
     */
    public static final int USE_TYPE_BATTERY = 2;

    /**
     * 类型1 车辆
     */
    public static final int USE_TYPE_DEVICE = 1;

    /**
     * 奖励方式，1按周期奖励，2按天奖励
     */
    public static final int REWARD_METHOD_ONCE = 1;
    public static final int REWARD_METHOD_DAY = 2;

    /**
     * 适配用途 1配送车 2家用车
     */
    public static final int PACKAGE_PURPOSE_DELIVERY = 1;
    public static final int PACKAGE_PURPOSE_HOUSEHOLD = 2;

    /**
     * 用户 ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 车行id（t_merchants）
     */
    @TableField(value = "merchants_id")
    private Long merchantsId;

    /**
     * 套餐名称
     */
    @TableField(value = "name")
    private String name;

    /**
     * 部署渠道  1：支付宝，2：微信
     */
    @TableField("channel")
    private Integer channel;

    /**
     * 适用群体  t_user_group id
     */
    @TableField("group_id")
    private Long groupId;

    /**
     * 使用类型 1 车辆 2 电池
     */
    @TableField("use_type")
    private Integer useType;

    /**
     * 套餐类型  1：长租，2：短租，3：分期购，4：全款购
     */
    @TableField("package_type")
    private Integer packageType;

    /**
     * 计费模式  1：先用后付，2：先付后用
     */
    @TableField("price_model")
    private Integer priceModel;

    /**
     * 押金， 分
     */
    @TableField("deposit")
    private Integer deposit;

    /**
     * 计费周期/付款期数
     */
    @TableField("period")
    private Integer period;

    /**
     * 周期租金/总价(购买)  1  2
     */
    @TableField("price")
    private Integer price;

    /**
     * 按日周期租金/每期金额    3 费用
     */
    @TableField("one_price")
    private Integer onePrice;

    /**
     * 警告余额
     */
    @TableField("warn_balance")
    private Integer warnBalance;

    /**
     * 警告天数
     */
    @TableField("warn_days")
    private Integer warnDays;

    /**
     * 警告小时
     */
    @TableField("warn_hours")
    private Integer warnHours;

    /**
     * 转月租价格
     */
    @TableField("buy_to_rent")
    private Integer buyToRent;

    /**
     * 是否有奖励 0：无，1：有
     */
    @TableField("reward_type")
    private Integer rewardType;

    /**
     * 触发条件 1到账再奖 2下单再奖
     */
    @TableField("trigger_condition")
    private Integer triggerCondition;

    /**
     * 限制条件 1仅限平台新用户， 2新老用户可用
     */
    @TableField("limit_condition")
    private Integer limitCondition;

    /**
     * 首期分润比例
     */
    @TableField("first_reward_rate")
    private BigDecimal firstRewardRate;

    /**
     * 后续分润比例
     */
    @TableField("renewal_reward_rate")
    private BigDecimal renewalRewardRate;

    /**
     * 分润次数
     */
    @TableField("divided_amount")
    private Integer dividedAmount;

    /**
     * 推荐奖励，千分比
     */
    @TableField("reward_rate")
    private BigDecimal rewardRate;

    /**
     * 单次分润奖励，千分比
     */
    @TableField("divided_rate")
    private BigDecimal dividedRate;

    /**
     * 多次分润奖励，千分比
     */
    @TableField("many_times_divided_rate")
    private BigDecimal manyTimesDividedRate;

    /**
     * 单个周期天数
     */
    @TableField("cycle_day")
    private Integer cycleDay;

    /**
     * 里程限制，公里
     */
    @TableField("mileage_limit")
    private Integer mileageLimit;

    /**
     * 状态  0:不可用，1：可用，2：删除
     */
    @TableField("status")
    private Integer status;

    /**
     * 所属配送公司（企业id）
     */
    @TableField("distri_compa_id")
    private Long distriCompaId;

    /**
     * 备注
     */
    @TableField(value = "remark")
    private String remark;

    /**
     * 创建时间
     */
    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 操作人
     */
    @TableField("operator_user")
    private Long operatorUser;

    /**
     * 修改时间
     */
    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    /**
     * 在use_type为2时存在 电池ID
     */
    @TableField("battery_id")
    private Long batteryId;

    /**
     * 电池提前日租金费用
     */
    @TableField("advance_fee")
    private Long advanceFee;

    /**
     * 电池逾期日租金费用
     */
    @TableField("overdue_fee")
    private Long overdueFee;

    /**
     * 电池部署渠道 1：支付宝，2：微信
     */
    @TableField("battery_channel")
    private String batteryChannel;

    /**
     * 0、正常 1、冻结 冻结关联 在电池品牌为禁用状态时的同步禁用 反之撤回之前状态
     */
    @TableField("freeze_association")
    private Integer freezeAssociation;

    /**
     * 奖励方式，1按周期奖励，2按天奖励
     */
    @TableField("reward_method")
    private Integer rewardMethod;


    /**
     * 关联车型
     */
    @TableField("vehicle_model_id")
    private Long vehicleModelId;

    /**
     * 适配用途 1配送车 2家用车
     */
    @TableField("package_purpose")
    private Integer packagePurpose;

    /**
     * 保底销售价
     */
    @TableField("base_price")
    private BigDecimal basePrice;

}
