package com.hw.common.core.entity.mq;

import lombok.Data;

//退款消息体
@Data
public class RefundReqMsg {

    public static final int ITEM_DEPOSIT=1;

    /**
     * 订单号
     */
    private String tradeNo;

    private String refundNo;

    private Long refundMoney;

    /**
     * 退款类型 1、押金 2、租金
     */
    private Integer itemType;

    private Integer payType;

    /**
     * 退款类型名称
     */
    private String refundReason;


    private String zhimaOutOrderNo;
}
