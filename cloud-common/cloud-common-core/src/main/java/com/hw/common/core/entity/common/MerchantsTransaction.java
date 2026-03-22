package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("t_merchants_transaction")
public class MerchantsTransaction {


    public static final int RATE_PAY_STATUS_DEF = 0;
    public static final int RATE_PAY_STATUS_PAY = 1;

    public static final int TRANSACTION_ACTION_TYPE_IN = 1;
    public static final int TRANSACTION_ACTION_TYPE_OUT = 2;

    public static final int TRANSACTION_STATUS_DEF = 0;
    public static final int TRANSACTION_STATUS_SUCCESS = 1;
    public static final int TRANSACTION_STATUS_FAIL = 2;
    public static final int TRANSACTION_STATUS_LOCK = 3;
    public static final int TRANSACTION_STATUS_ROLLBACK = 4;

    //支付类型 支付宝
    public static final int PAY_TYPE_ALI = 1;
    //支付类型 微信
    public static final int PAY_TYPE_WX = 2;

    //支付宝代扣
    public static final int PAY_TYPE_ALI_AUTO_DEDUCTION = 3;
    //押金抵扣
    public static final int PAY_TYPE_DEPOSIT_DEDUCTION = 4;
    //租金抵扣
    public static final int PAY_TYPE_RENT_DEDUCTION = 5;
    //代金券抵扣
    public static final int PAY_TYPE_COUPON_MONEY_DEDUCTION = 6;
    //抵租券抵扣
    public static final int PAY_TYPE_COUPON_RENT_DEDUCTION = 7;
    //免单
    public static final int PAY_TYPE_FREE_ORDER = 8;

    public static final String COST_TYPE = "costType";

    //交易类型
    //充值
    public static final int ITEM_RECHARGE = 1;
    //提现
    public static final int ITEM_WITHDRAWAL = 2;
    //转账
    public static final int ITEM_TRANSFER = 3;
    //押金
    public static final int ITEM_DEPOSIT = 4;
    //租车分期(租金)
    public static final int ITEM_INSTALMENT = 5;
    //服务费用保险 (商户保障服务)
    public static final int ITEM_INSURANCE = 6;
    //损耗费用
    public static final int ITEM_LOSS = 7;
    //服务费
    public static final int ITEM_SERVICE = 8;
    //银行
    public static final int ITEM_BANK = 9;
    //买车
    public static final int ITEM_SELL = 10;
    //推荐
    public static final int ITEM_RECOMMEND = 11;
    //分润处理
    public static final int ITEM_SHARE = 12;
    //分期购车
    public static final int ITEM_BUY_INSTALMENT = 13;
    //逾期费用
    public static final int ITEM_ARREARS = 14;
    //技术费
    public static final int ITEM_SERVICE_CHARGE = 15;
    //渠道推荐
    //渠道取车佣金
    public static final int ITEM_CHANNEL_GET = 16;
    //渠道还车佣金
    public static final int ITEM_CHANNEL_RETURN = 17;
    //尾款
    public static final int ITEM_RETURN_END_MONEY = 18;
    //违章
    public static final int ITEM_RETURN_TRAFFIC = 19;
    //寻车费
    public static final int ITEM_FIND = 20;
    //电池提报支出
    public static final int ITEM_BATTERY_OUT = 21;
    //电话卡分销佣金
    public static final int ITEM_PHONE_CARD_DISTRIBUTION_COMMISSION = 22;
    //电话卡推广佣金
    public static final int ITEM_PHONE_CARD_PROMOTION_COMMISSION = 23;
    //商品购买装备
    public static final int ITEM_SHOP = 24;
    //商品购买配件
    public static final int ITEM_SHOP_ACCESSORY = 25;
    //用户自定义缴费
    public static final int ITEM_USER_DEFINED = 26;
    /**
     * 使用类型 1、车辆
     */
    public static final int USE_TYPE_DEVICE = 1;

    /**
     * 使用类型 2、电池
     */
    public static final int USE_TYPE_BATTERY = 2;

    /**
     * 使用类型 3、电话卡
     */
    public static final int USE_TYPE_TYPE_PHONE_CARD = 3;


    /**
     * 商品
     */
    public static final int USE_TYPE_TYPE_GOODS = 4;


    /**
     * 缴费
     */
    public static final int USE_TYPE_TYPE_DEFINED = 6;

    /**
     * 配件
     */
    public static final int USE_TYPE_TYPE_ACCESSORY = 5;


    @TableId(value = "transaction_pk", type = IdType.AUTO)
    private Long transactionPk;

    @TableField(value = "merchants_account_pk")
    private Long merchantsAccountPk;

    @TableField(value = "trade_no")
    private String tradeNo;

    @TableField(value = "transaction_name")
    private String transactionName;

    /**
     * 交易类型 1 充值 2 提现  3 转账 4 押金 5 租车分期 6 服务费用保险 7 损耗费用 8 服务费 9 银行 10 sell 买车
     * 11 recommend 推荐 12 Share 13 分期购车 14逾期费用 15 技术费 16 取车佣金 17 还车佣金 18 还车尾款 19 违章 20 寻车费
     * 24、商品购买装备 25、商品购买配件
     */
    @TableField(value = "transaction_item")
    private Integer transactionItem;

    /**
     *
     */
    @TableField(value = "sub_item")
    private Integer subItem;

    /**
     * 1 进账 2 出
     */
    @TableField(value = "transaction_action_type")
    private Integer transactionActionType;

    @TableField(value = "transaction_amount")
    private Long transactionAmount;


    @TableField(value = "user_pk")
    private Long userPk;

    @TableField(value = "device_pk")
    private Long devicePk;


    /**
     * 0 默认 1 成功 2 失败 3 冻结 4 退款
     */
    @TableField(value = "transaction_status")
    private Integer transactionStatus;

    @TableField(value = "detail")
    private String detail;

    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    @TableField(value = "transaction_date")
    private long transactionDate;

    /**
     * 支付 1 支付宝 2 微信
     */
    @TableField(value = "pay_type")
    private Integer payType;


    @TableField(value = "extend_parameter")
    private String extendParameter;

    /**
     * 原始价格
     */
    @TableField(value = "transaction_original")
    private Long transactionOriginal;

    /**
     * 费率
     */
    @TableField(value = "rate")
    private BigDecimal rate;

    /**
     * 费用
     */
    @TableField(value = "rate_amount")
    private Long rateAmount;


    /**
     * 余额
     */
    @TableField(value = "balance")
    private Long balance;

    /**
     * 费率支付 状态  0 未支付 1 已支付
     */
    @TableField(value = "rate_pay_status")
    private Integer ratePayStatus = RATE_PAY_STATUS_PAY;

    //    渠道ID
    @TableField(value = "channel_pk")
    private Long channelPk;

    /**
     * 订单编号
     */
    @TableField(value = "order_pk")
    private Long orderPk;

    /**
     * 1 车辆 2 电池 3、电话卡
     */
    @TableField(value = "use_type")
    private Integer useType;

    @TableField(exist = false)
    private String transactionAmountStr;

    @TableField(exist = false)
    private String balanceStr;

}
