package com.hw.common.core.vo.pay;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @Description 芝麻免押回调VO
 * @PackageName com.hw.core.vo.pay
 * @Classname AlipayZhimaNotifyVO
 * @Author hewen
 * @Date 2023/6/17 15:43
 */
@Data
public class AlipayZhimaNotifyVO implements Serializable {

    private static final long serialVersionUID = 7847479301713001756L;

    /**
     * 支付宝资金授权订单号。
     */
    private String authNo;

    /**
     * 商家的资金授权订单号。
     */
    private String outOrderNo;

    /**
     * 商家资金操作流水号。
     */
    private String outRequestNo;

    /**
     * 资金操作类型，枚举值如下：
     FREEZE：冻结。
     UNFREEZE：解冻。
     PAY：转交易。
     */
    private String operationType;

    /**
     * 本次操作冻结的金额。

     单位为：元（人民币），精确到小数点后两位。
     */
    private BigDecimal amount;

    /**
     * 付款方支付宝账号 UID。
     */
    private String payerUserId;

    /**
     * 预授权类型，目前支持 CREDIT_AUTH(信用预授权); 商家可根据该标识来判断该笔预授权的类型，当返回值为"CREDIT_AUTH"表明该笔预授权为信用预授权，没有真实冻结资金；当返回值为空或者不为"CREDIT_AUTH"则表明该笔预授权为普通资金预授权，会冻结用户资金。
     */
    private String preAuthType;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


}
