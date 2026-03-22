package com.hw.common.core.constants.order;

/**
 * @Description (订单状态常量)
 * @PackageName com.hw.core.constants.order
 * @Classname OrderStatusConstants
 * @Author hewen
 * @Date 2023/5/19 11:14
 */
public class OrderStatusConstants {

    /**
     * 订单 支付状态 0 默认 1 支付成功 2 关闭 3 分期中 4 分期结束 5 超时 6 还车中  7 已还车  8 延期 9 出售 10、使用中 11、逾期 12、待绑车 13、已买断
     */
    public static final int ORDER_STATUS_DEF = 0;

    public static final int ORDER_STATUS_PAY_SUCCESS = 1;

    public static final int ORDER_STATUS_CLOSE = 2;

    public static final int ORDER_STATUS_IN_INSTALLMENT = 3;

    public static final int ORDER_STATUS_INSTALLMENT_END = 4;

    public static final int ORDER_STATUS_INSTALLMENT_TIMIE_OUT = 5;

    public static final int ORDER_STATUS_IN_RETURN_DEVICE = 6;

    public static final int ORDER_STATUS_RETURN_DEVICE_END = 7;

    public static final int ORDER_STATUS_DELAY = 8;

    public static final int ORDER_STATUS_SELL = 9;

    public static final int ORDER_STATUS_USE = 10;

    public static final int ORDER_STATUS_OVER_DUE = 11;

    //12、买断
    public static final int ORDER_STATUS_BUYOUT = 12;

    //13、待绑车
    public static final int ORDER_STATUS_NO_BINDING = 13;
}
