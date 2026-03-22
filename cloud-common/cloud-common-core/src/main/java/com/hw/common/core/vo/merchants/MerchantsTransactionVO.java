package com.hw.common.core.vo.merchants;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.hw.common.core.entity.common.MerchantsTransaction;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Description (商户交易VO)
 * @PackageName com.hw.entity.merchants.vo
 * @Classname MerchantsTransactionVO
 * @Author hewen
 * @Date 2023/3/7 10:47
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MerchantsTransactionVO extends MerchantsTransaction {

    /**
     * 商户名称
     */
    @JsonIgnore
    private transient String merchantsName;

    /**
     * 渠道名称
     */
    @JsonIgnore
    private transient String channelName;

    /**
     * 付款收款方用户名称
     */
    @JsonIgnore
    private transient String userName;

    /**
     * 最终对象名称（最终在收支明细中回显出来的名称）
     */
    private transient String objectName;

    /**
     * 业务员
     */
    private Long salesman;

    /**
     * 商户id
     */
    private Long merchantsId;

    /**
     * 商品名称
     */
    private String goodsName;
}
