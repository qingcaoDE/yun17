package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
@TableName("t_coupon")
public class
Coupon {
//    1 代金券 2抵时券 3抵租券

	public static final int TYPE_MONEY = 1;

	public static final int TYPE_TIME = 2;

	public static final int TYPE_RENT = 3;

	public static final int UNIT_TYPE_MONEY = 1;

	public static final int UNIT_TYPE_DAY = 2;

	public static final int OPEN_MINIMUM_CLOSE = 0;

	public static final int OPEN_MINIMUM_OPEN = 1;

	public static final int STATUS_NO = 0; //禁用

	public static final int STATUS_OK = 1; //正常

	public static final int STATUS_DEL = 2;//删除

	public static final int RECEIVE_NO = 0;

	public static final int RECEIVE_YES = 1;

	public static final int USE_SCOPE_ALL = 0;

	public static final int USE_SCOPE_RENT = 1;

	public static final int USE_SCOPE_BUY = 2;

	public static final int USE_SCOPE_BATTERY_RENT = 3;

	/**
	 * 上下架，1上架
	 */
	public static final int ONLINE = 1;

	/**
	 * 上下架，2下架
	 */
	public static final int OFFLINE = 2;

	/**
	 * 发放方式，1、手动定向发送
	 */
	public static final int MANUAL = 1;

	/**
	 * 发放方式，2、用车结单后自动发送
	 */
	public static final int AUTO = 2;

	/**
	 * 发放方式，3、用户主动领取
	 */
	public static final int USER_FETCH = 3;

	//1 租车 2 电池
	public static final int TYPE_DEVICE = 1;

	public static final int TYPE_BATTERY = 2;

	@TableId(value = "coupon_pk", type = IdType.AUTO)
	private Long couponPk;

	@TableField(value = "merchants_pk")
	private Long merchantsPk;

	//优惠券名称
	@TableField(value = "coupon_name")
	private String couponName;

	//1 代金券 2抵时券 3抵租券
	@TableField(value = "type")
	private Integer type;

	/**
	 * 抵用单位    1 金钱 2 天数
	 */
	@TableField(value = "unit_type")
	private Integer unitType;

	/**
	 * 抵用数量   面额 抵用金额或时间
	 */
	@TableField(value = "deduction_amount")
	private Long deductionAmount;

	//数量
	@TableField(value = "coupon_num")
	private Integer couponNum;

	//库存
	@TableField(value = "stock_num")
	private Integer stockNum;

	//有效期 单位 天
	@TableField(value = "term_validity")
	private Integer termValidity;

	//使用最低门槛费用
	@TableField(value = "minimum_charge_amount")
	private Long minimumChargeAmount;

	//门槛 0 默认关闭 1 启用
	@TableField(value = "open_minimum")
	private Integer openMinimum;

	@TableField(value = "remarks")
	private String remarks;

	@TableField(value = "create_time")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date createTime;

	@TableField(value = "update_time")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date updateTime;

	@TableField(value = "status")
	private Integer status;

	/**
	 * 适用范围 0 全部通用 1、租车 抵扣 2 买车抵扣 3、电池代金券
	 */
	@TableField(value = "use_scope")
	private Integer useScope;

	/**
	 * 发放方式，1、手动定向发送，2、用车结单后自动发送 3、用户主动领取
	 */
	@TableField("distribution_type")
	private Integer distributionType;

	/**
	 * 上下架，1上架，2下架
	 */
	@TableField("on_off_line")
	private Integer onOffLine;

	@TableField(exist = false)
	private String merchantsName;

	/**
	 * 0 未领取 1 领取
	 */
	@TableField(exist = false)
	private Integer receive;

	//发放数量
	@TableField(exist = false)
	private int grandNum;

	/**
	 * 已领取数量
	 */
	@TableField(exist = false)
	private Integer receivedCount;

	/**
	 * 未领取数量
	 */
	@TableField(exist = false)
	private Integer unclaimedCount;

	/**
	 * 剩余量
	 */
	@TableField(exist = false)
	private Integer surplusCount;

	/**
	 * 使用数量
	 */
	@TableField(exist = false)
	private Integer usedCount;

	/**
	 * 使用类型 1 车辆 2 电池
	 */
	@TableField(value = "use_type")
	private Integer useType;

	/**
	 * 电池品牌id
	 */
	@TableField(value = "battery_brand_id")
	private Long batteryBrandId;

	/**
	 * 0、正常 1、冻结 冻结关联 在电池品牌为禁用状态时的同步禁用 反之撤回之前状态
	 */
	@TableField("freeze_association")
	private Integer freezeAssociation;

	/**
	 * 电池品牌名称
	 */
	private transient String batteryBrandName;

}
