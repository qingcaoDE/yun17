package com.hw.common.core.entity.mq;

import lombok.Data;

@Data
public class RefundMsg {

    public static final int SUBTYPE_DEPOSIT = 1;
    public static final int SUBTYPE_INSTALMENT = 2;
    public static final int SUBTYPE_SHOP = 4;

    private String orderId;

    private String refundId;

    private String status;

    private String refundDesc;

    private int orderType;

    private String userId;

    private int subType;

}
