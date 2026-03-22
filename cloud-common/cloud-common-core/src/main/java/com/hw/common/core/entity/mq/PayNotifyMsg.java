package com.hw.common.core.entity.mq;

import lombok.Data;

@Data
public class PayNotifyMsg {

  private String orderId;

  private String userId;

  private long totalAmount = 0;

  private String attach;

  private String result;

  private String payType;

  private int orderType;

  private String notifyTime;
}
