package com.hw.common.core.entity.mq;

public enum MqTag {
    /**
     * 延时 超时订单
     */
    PAY_ORDER_DELAY,
    /**
     * 提现申请
     */
    USER_WITHDRAW_REQ,
    /**
     * 退款申请
     */
    USER_REFUND_REQ,
    /**
     * 支付结果
     */
    USER_PAY_RESULT,
    /**
     * 提现结果
     */
    USER_WITHDRAW_RESULT,
    /**
     * 退款结果
     */
    USER_REFUND_RESULT,
    /**
     * 企业充值结果
     */
    COMPANY_RECHARGE_RESULT,

    /**
     * 企业提现结果
     */
    COMPANY_WITHDRAW_RESULT,

    /**
     * 企业提现请求
     */
    COMPANY_WITHDRAW_REQ;

}
