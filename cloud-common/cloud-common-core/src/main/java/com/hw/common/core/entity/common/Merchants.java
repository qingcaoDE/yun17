package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Time;
import java.util.Date;

/**
 * @author Administrator
 * @version 1.0.0
 * @Description 商户（车行）
 */
@Data
@TableName("t_merchants")
public class Merchants implements Serializable {

	private static final long serialVersionUID = -41651L;

	// 0:不可用，1：可用，2：删除
	public static final int STATUS_OK = 1;

	public static final int STATUS_DEL = 2;

	/**
	 * 1 直营 2 代理 3 普通商户
	 */
	public static final int MERCHANTS_TYPE_DEF = 1;

	public static final int MERCHANTS_TYPE_AGENT = 2;

	public static final int MERCHANTS_TYPE_COMMON = 3;

	//商户性质 1、企业
	public static final int MERCHANTS_NATURE_ENTERPRISE = 1;

	//商户性质 2、个体工商户
	public static final int MERCHANTS_NATURE_PERSON = 2;

	public static final int SYNC_NO = 0;

	public static final int SYNC_YES = 1;

	//提现状态 0、已冻结
	public static final Integer WITHDRAW_MONEY_FREEZE = 0;

	//提现状态 1、正常
	public static final Integer WITHDRAW_MONEY_NORMAL = 1;

	/**
	 * 用户 ID
	 */
	@TableId(value = "id", type = IdType.AUTO)
	private Long id;

	/**
	 * 车行名称
	 */
	@TableField(value = "name")
	private String name;

	/**
	 * 车行地址
	 */
	@TableField(value = "address")
	private String address;

	/**
	 * 联系人
	 */
	@TableField(value = "contact")
	private String contact;

	/**
	 * 联系电话
	 */
	@TableField(value = "phone")
	private String phone;

	/**
	 * 税号
	 */
	@TableField(value = "taxation_no")
	private String taxationNo;

	/**
	 * 状态  0:不可用，1：可用，2：删除
	 */
	@TableField("status")
	private Integer status;

	/**
	 * 提现状态 0、已冻结 1、正常
	 */
	@TableField("withdraw_money_status")
	private Integer withdrawMoneyStatus;

	/**
	 * 备注
	 */
	@TableField("remark")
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
	 * 经度
	 */
	@TableField("longitude")
	private String longitude;

	/**
	 * 维度
	 */
	@TableField("latitude")
	private String latitude;

	/**
	 * 营业开始时间
	 */
	@TableField("business_hours_start")
	private Time businessHoursStart;

	/**
	 * 营业结束时间
	 */
	@TableField("business_hours_end")
	private Time businessHoursEnd;

	//合作协议
	@TableField("cooperation_agreement")
	private String cooperationAgreement;

	//营业执照
	@TableField("business_license")
	private String businessLicense;

	//区块链注册
	@TableField("blockchain_register")
	private Integer blockchainRegister;

	/**
	 * 省
	 */
	@TableField("province")
	private String province;

	/**
	 * 市
	 */
	@TableField("city")
	private String city;

	/**
	 * 区
	 */
	@TableField("district")
	private String district;

	/**
	 * 账号类型 1、直营账号  2、代理商 3、普通商户 10 车辆厂家 11、中控厂家
	 */
	@TableField("merchants_type")
	private Integer merchantsType;

	/**
	 * 阿里区块链注册机构ID
	 */
	@TableField("organization_id")
	private String organizationId;

	/**
	 * 商户性质  1、企业  2、个体工商户
	 */
	@TableField("merchants_nature")
	private Integer merchantsNature;

	/**
	 * 负责人
	 */
	@TableField("responsible_name")
	private String responsibleName;

	/**
	 * 负责人证件号码
	 */
	@TableField("responsible_idcard")
	private String responsibleIdcard;

	/**
	 * 是否需要同步数据到交管 是否违章对接 1、是 0、否
	 */
	@TableField("sync_order")
	private Integer syncOrder;

	/**
	 * 处理违章费用率
	 */
	@TableField("violation_rate")
	private BigDecimal violationRate;

	/**
	 * 违章对接地址
	 */
	@TableField("violation_url")
	private String violationUrl;

	/**
	 * 接收用户租电池或电池续租时的短信
	 */
	@TableField("battery_phone")
	private String batteryPhone;

}
