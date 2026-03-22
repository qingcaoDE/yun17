package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("t_user_order")
public class UserOrder {

    public static final int CHANNEL_ALIPAY = 1;

    public static final int CHANNEL_WX = 2;

    public static final int ORDER_STATUS_DEF = 0;

    public static final int ORDER_STATUS_WAIT_PAY = 1;

    public static final int ORDER_STATUS_PAY_SUCCESS = 2;

    public static final int ORDER_STATUS_PAY_TIMEOUT = 3;

    public static final int ORDER_STATUS_PAY_CLOSE = 4;

    public static final int ORDER_TYPE_USER = 1;

    public static final int ORDER_TYPE_ENTERPRISE = 2;

    public static final int PAYMENT_TYPE_BUY_USE = PackageInfo.PRICE_MODEL_BUY_USE;

    public static final int PAYMENT_TYPE_USE_BUY = PackageInfo.PRICE_MODEL_USE_BUY;

    //订单最终状态定义
    //买车最终订单状态
    public static final int ORDER_FINAL_STATUS_STARTING = 1;//还款进行中

    public static final int ORDER_FINAL_STATUS_STOP = 2;//还款终止

    public static final int ORDER_FINAL_STATUS_FAIL = 3;//还款失败

    public static final int ORDER_FINAL_STATUS_END = 4;//还款已结清

    //租车订单状态
    public static final int ORDER_FINAL_STATUS_RENT_OVER = 5;//租用逾期

    public static final int ORDER_FINAL_STATUS_RENT_DELAY = 6;//租用延期中

    public static final int ORDER_FINAL_STATUS_RENT_FREZEE = 7;//租用冻结

    public static final int ORDER_FINAL_STATUS_UN_AUDIT = 8;//还车待审

    public static final int ORDER_FINAL_STATUS_AUDIT = 9;//已还车

    public static final int ORDER_FINAL_STATUS_RENT = 10;//租用中

    public static final int ORDER_FINAL_STATUS_WAIT_BANDING = 11;//待绑车

    public static final int ORDER_FINAL_STATUS_BUYOUT = 12;//已买断

    public static final int ORDER_FINAL_STATUS_CANCEL = 13;//已取消

    public static final int ORDER_FINAL_STATUS_TIMEOUT = 14;//超时


    //分期状态
    public static final int ORDER_INSTALENT_DELAY_NO = 0;//未逾期

    public static final int ORDER_INSTALENT_DELAY_YES = 1;//逾期


    public static final int TYPE_RENT = 1;

    public static final int TYPE_BUY = 2;

    public static final int LEASE_SYNC_DEF = 0;

    public static final int LEASE_SYNC_OK = 1;

    public static final int LEASE_SYNC_ERROR = 2;


    //分享渠道类型 1 用户 2 渠道
    public static final int RECOMMEND_CHANNEL_TYPE_USER = 1;

    public static final int RECOMMEND_CHANNEL_TYPE_CHANNEL = 2;

    //预授权类型，1、信用授权
    public static final int PRE_AUTH_TYPE_CREDIT = 1;

    //预授权类型，2、押金授权
    public static final int PRE_AUTH_TYPE_MONEY = 2;

    //预授权状态 1、已解冻
    public static final int PRE_AUTH_STATUS_ONE = 1;

    //预授权状态 2、未解冻
    public static final int PRE_AUTH_STATUS_TOW = 2;


    //1 租车 2 电池 3 电话卡
    public static final int ORDER_SUB_TYPE_DEVICE = 1;
    public static final int ORDER_SUB_TYPE_BATTERY = 2;
    public static final int ORDER_SUB_TYPE_PHONE_CARD = 3;

    //统计状态 0、默认 1、关闭 2、支付成功 3、还车中 4、成功还车
    public static final int STATS_DEF = 0;
    public static final int STATS_CLOSE = 1;
    public static final int STATS_PAY_SUCCESS = 2;
    public static final int STATS_APPLY_RETURN = 3;
    public static final int STATS_RETURN_SUCCESS = 4;


    //车辆绑定状态0 未绑定 1已绑定
    public static final int BINDING_STATUS_NO = 0;
    public static final int BINDING_STATUS_YES = 1;

    //是否买断0 否 1 是
    public static final int BUYOUT_STATUS_NO = 0;
    public static final int BUYOUT_STATUS_YES = 1;


    @TableId(value = "order_pk", type = IdType.AUTO)
    private Long orderPk;

    //交易流水号
    @TableField(value = "trade_no")
    private String tradeNo;

    /**
     * 用户id
     */
    @TableField(value = "user_pk")
    private Long userPk;

    /**
     * 订单车辆id
     */
    @TableField(value = "order_device_pk")
    private Long orderDevicePk;

    /**
     * 商户id
     */
    @TableField(value = "merchants_pk")
    private Long merchantsPk;

    /**-
     * 套餐id
     */
    @TableField(value = "fee_package_pk")
    private Long feePackagePk;

    /**
     * 付款方式 1 先付后用 ,2 先用后付
     */
    @TableField(value = "payment_type")
    private Integer paymentType;

    //押金
    @TableField(value = "deposit_amount")
    private Long depositAmount;

    //信用积分
    @TableField(value = "credit_scor")
    private String creditScor;

    //服务费
    @TableField(value = "service_charge_amount")
    private Long serviceChargeAmount;

    //租金
    @TableField(value = "rent_amount")
    private Long rentAmount;

    /**
     * 联系人
     */
    @TableField(value = "contacts")
    private String contacts;

    //邀请码
    @JsonIgnore
    @TableField(value = "invite_code")
    private String inviteCode;

    /**
     * 优惠券id
     */
    @JsonIgnore
    @TableField(value = "user_coupon_pk")
    private Long userCouponPk;

    @JsonIgnore
    //车行保险
    @TableField(value = "company_insurance_pk")
    private String companyInsurancePk;

    //平台保险
    @JsonIgnore
    @TableField(value = "system_insurance_pk")
    private String systemInsurancePk;

    @TableField(value = "company_insurance_free_amount")
    private Long companyInsuranceFreeAmount;

    @TableField(value = "system_insurance_free_amount")
    private Long systemInsuranceFreeAmount;

    /**
     * 订单金额
     */
    @TableField(value = "order_amount")
    private Long orderAmount;

    /**
     * 支付类型 1：支付宝,  2: 微信
     */
    @TableField(value = "pay_type")
    private Integer payType;

    /**
     * 订单状态 0 默认 2 支付成功 3 超时 4 关闭
     */
    @TableField(value = "order_status")
    private Integer orderStatus;

    //    @JsonIgnore
    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @JsonIgnore
    @TableField(value = "update_time")
    private Date updateTime;

    @JsonIgnore
    @TableField(value = "pay_time")
    private Date payTime;

    /**
     * 超时时间
     */
    @JsonIgnore
    @TableField(value = "time_out")
    private Date timeOut;

    @TableField(value = "flow_id")
    private String flowId;

    @TableField(value = "file_id")
    private String fileId;

    /**
     * 先付后用第一期金额
     */
    @TableField(value = "first_instalments")
    private Long firstInstalments;

    /**
     * 优惠券抵扣金额
     */
    @TableField(value = "coupon_amount")
    private Long couponAmount;

    /**
     * 来源
     */
    @TableField(value = "source_id")
    private Long sourceId;

    /**
     * 来源标签
     */
    @TableField(value = "source_label_id")
    private Long sourceLabelId;

    /**
     * 订单类型 1 普通用户 2 企业用户
     */
    @TableField(value = "order_type")
    private Integer orderType;

    /**
     * 减免前总金额
     */
    @TableField(value = "order_total_amount")
    private Long orderTotalAmount;

    /**
     * 标签名称
     */
    @TableField(value = "label_name")
    private String labelName;

    /**
     * 订单初始化里程
     */
    @TableField(value = "init_mileage")
    private BigDecimal initMileage;

    /**
     * 订单里程
     */
    @TableField(value = "order_mileage")
    private BigDecimal orderMileage;


    /**
     * 里程计算标识  0默认 1停止计算
     */
    @TableField(value = "cal_mileage_flag")
    private Integer calMileageFlag;

    /**
     * 下次分期付款时间
     */
    @TableField(value = "last_instalment_date")
    private Date lastInstalmentDate;

    /**
     * 套餐类型  1：长租，2：短租，3：分期购，4：全款购 5、租电池
     */
    @TableField(value = "package_type")
    private Integer packageType;

    /**
     * 单次价格
     */
    @TableField(value = "one_price")
    private Long onePrice;

    /**
     * 统计状态 0、默认 1、关闭 2、支付成功 3、还车中 4、成功还车
     */
    @TableField(value = "state")
    private Integer state;


    @TableField(value = "next_instalment_date")
    private Date nextInstalmentDate;

    @TableField(value = "one_instalment_day")
    private Integer oneInstalmentDay;


    @TableField(value = "contract_number")
    private String contractNumber;


    @TableField(value = "next_pay_date")
    private Date nextPayDate;

    @TableField(value = "price_model")
    private Integer priceModel;

    /**
     * 保险单号
     */
    @TableField(value = "user_insurance_no")
    private String userInsuranceNo;

    /**
     * 芝麻免押商家订单号
     */
    @TableField(value = "zhima_out_order_no")
    private String zhimaOutOrderNo;

    @TableField(value = "buy_full_paymen")
    private Long buyFullPaymen;

    @TableField(value = "original_buy_full_paymen")
    private Long originalBuyFullPaymen;

    @TableField(value = "original_deposit_amount")
    private Long originalDepositAmount;

    @TableField(value = "original_company_insurance_amount")
    private Long originalCompanyInsuranceAmount;

    @TableField(value = "original_first_instalments_amount")
    private Long originalFirstInstalmentsAmount;

    @TableField(value = "lease_sync")
    private Integer leaseSync;

    @JsonIgnore
    @TableField(value = "recommend_channel_type")
    private Integer recommendChannelType;

    @JsonIgnore
    @TableField(value = "recommend_id")
    private Long recommendId;

    /**
     * 备注
     */
    @TableField(value = "remark")
    private String remark;

    /**
     * 芝麻免押金额
     */
    @TableField(value = "zhima_deposit_amount")
    private Long zhimaDepositAmount;

    /**
     * 预授权类型，1、信用授权 2、押金授权
     */
    @TableField(value = "pre_auth_type")
    private Integer preAuthType;

    /**
     * 解冻时间
     */
    @TableField(value = "thawing_time")
    private Date thawingTime;

    /**
     * 预授权状态 1、已解冻 2、未解冻
     */
    @TableField(value = "pre_auth_status")
    private Integer preAuthStatus;

    /**
     * 合作伙伴id
     */
    @TableField(value = "cooperation_partner_id")
    private Long cooperationPartnerId;

    /**
     * 穿透id
     */
    @TableField(value = "penetrate_id")
    private String penetrateId;

    /**
     * 合同地址 新代扣
     */
    @TableField(value = "contract_url")
    private String contractUrl;

    /**
     * 1 车辆 2 电池
     */
    @TableField(value = "order_sub_type")
    private Integer orderSubType;

    /**
     * 套餐类型
     */
    @TableField(value = "package_info_json")
    private String packageInfoJson;

    /**
     * 下单渠道 1  支付宝 2 微信
     */
    @TableField(value = "order_channel")
    private Integer orderChannel;


    @TableField(value = "order_start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date orderStartTime;


    @TableField(value = "order_end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date orderEndTime;

    /**
     * 电池 换电手机号
     */
    @TableField(value = "contact_phone")
    private String contactPhone;


    @TableField(value = "extend_parameter")
    private String extendParameter;

    @TableField(value = "subject")
    private String subject;

    @TableField(value = "third_order_no")
    private String thirdOrderNo;

    /**
     * 紧急联系人
     */
    @TableField(value = "emergency_contacts")
    private String emergencyContacts;

    /**
     * 车辆绑定状态0 未绑定 1已绑定
     */
    @TableField(value = "binding_status")
    private Integer bindingStatus;

    /**
     * 车辆绑定超时时间
     */
    @TableField(value = "binding_time_out")
    private Date bindingTimeOut;

    /**
     * 折旧比例：该值≥0和≤100
     */
    @TableField(value = "depreciation_rate")
    private BigDecimal depreciationRate;

    /**
     * 是否买断0 否 1 是
     */
    @TableField(value = "buyout_status")
    private Integer buyoutStatus;

}
