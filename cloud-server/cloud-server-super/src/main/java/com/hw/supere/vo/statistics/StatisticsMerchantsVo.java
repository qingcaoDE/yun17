package com.hw.supere.vo.statistics;

import lombok.Data;

/**
 * 获取统计商户
 *
 * @author dingshijun
 * @date 2022-09-12
 **/
@Data
public class StatisticsMerchantsVo {

    /**
     * 商户id
     */
    private Long merchantsId;

    /**
     * 商户名称
     */
    private String merchantsName;

}
