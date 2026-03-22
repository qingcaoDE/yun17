package com.hw.common.core.entity.mq;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class TransferResultMsg {

    private String orderId;

    private String result;

    private String desc;

    private String code;
}