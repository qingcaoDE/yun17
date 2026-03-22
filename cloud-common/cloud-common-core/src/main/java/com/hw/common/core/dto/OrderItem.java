package com.hw.common.core.dto;

import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotEmpty;
import java.io.Serializable;

@Setter
@Getter
public class OrderItem implements Serializable {

  private static final long serialVersionUID = -768030713268864810L;

  private String userId;

  private long totalAmount = 0;

  private String sub;

  private String orderId;

  private String openId;
  //详情信息
  private String detail;

  private String spbillIp;

  //附加数据
  private String attach;

  // 1 alipay  2  wxpay
  @NotEmpty(message = "支付类型不能为空 1 alipay 2 wxpay")
  private String payType;
  //支付小类型 区分 扫码，客户端，H5支付等
  @NotEmpty(message = "支付方式不能为空 APP PC H5")
  private String subPayCode;


  private int orderType = 0;

}
