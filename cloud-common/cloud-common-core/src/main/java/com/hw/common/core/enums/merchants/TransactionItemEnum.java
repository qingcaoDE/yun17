package com.hw.common.core.enums.merchants;

/**
 * @Description (交易类型枚举)
 * @PackageName com.hw.enums.merchants
 * @Classname TransactionItemEnum
 * @Author hewen
 * @Date 2023/3/7 11:14
 */
public enum TransactionItemEnum {

//    交易类型 1 充值 2 提现  3 转账 4 押金 5 租车租金 6 商户保障服务费 7 损耗费用 8 服务费 9 银行 10 买车
//      11 推荐奖励 12 分润 13 分期购车 14 逾期费用 15 技术费 16 取车佣金 17 还车佣金 18 还车尾款 19 违章收入 20 寻车费 21 电池提报支出
//      101 技术服务费 102 平台保障服务费 103 代扣手续费 104 支付6‰手续费 111 全款购
    ITEM_RECHARGE(1, "充值"),
    ITEM_WITHDRAWAL(2, "提现"),
    ITEM_TRANSFER(3, "转账"),
    ITEM_DEPOSIT(4, "押金"),
    ITEM_INSTALMENT(5, "租车租金"),
    ITEM_INSURANCE(6, "商户保障服务费"),
    ITEM_LOSS(7, "损耗费用"),
    ITEM_SERVICE(8, "服务费"),
    ITEM_BANK(9, "银行提报金额"),
    ITEM_SELL(10, "买车"),
    ITEM_RECOMMEND(11, "推荐奖励"),
    ITEM_SHARE(12, "分润奖励"),
    ITEM_BUY_INSTALMENT(13, "分期购车"),
    ITEM_ARREARS(14, "逾期费用"),
    ITEM_SERVICE_CHARGE(15, "技术服务费"),
    ITEM_CHANNEL_GET(16, "取车佣金支出"),
    ITEM_CHANNEL_RETURN(17, "还车佣金"),
    ITEM_RETURN_END_MONEY(18, "还车尾款"),
    ITEM_RETURN_TRAFFIC(19, "违章收入"),
    ITEM_FIND(20, "寻车费"),
    ITEM_PHONE_CARD_DISTRIBUTION_COMMISSION(22, "电话卡分销佣金"),
    ITEM_PHONE_CARD_PROMOTION_COMMISSION(23, "电话卡推广佣金"),
    ITEM_SHOP_ACCESSORY(24, "骑手装备"),
    ITEM_SHOP(25, "配件"),
    ITEM_USER_DEFINED(26, "用户自定义缴费"),

    TECHNICAL_SERVICE_FEE(101, "技术服务费"),
    PLATFORM_SECURITY_SERVICE_FEE(102, "平台保障服务费"),
    WITHHOLDING_HANDLING_FEES(103, "代扣手续费"),
    PAY_HANDLING_FEE_OF(104, "支付6‰手续费"),
    FULL_PAYMENT_PURCHASE(111, "全款购"),
    END(Integer.MAX_VALUE, "");
    private final Integer code;

    private final String name;

    public Integer getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    TransactionItemEnum(Integer code, String name) {
        this.code = code;
        this.name = name;
    }

    public static TransactionItemEnum getTransactionItem(Integer code) {
        for (TransactionItemEnum ele : values()) {
            if (ele.getCode().equals(code)) {
                return ele;
            }
        }
        return null;
    }

    public static String getName(Integer code) {
        for (TransactionItemEnum ele : values()) {
            if (ele.getCode().equals(code)) {
                return ele.getName();
            }
        }
        return null;
    }

}
