package com.hw.common.core.req.order;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * description: 还车审核req
 * author:dyx
 * date:2024/1/4 14:49
 **/
@Data
public class ReturnDeviceReq implements Serializable {
    private static final long serialVersionUID = -1038207675414713383L;

    /**
     * 1 有损耗  2 没有损耗
     */
    public static final Integer LOSS_YES = 1;
    public static final Integer LOSS_NO = 2;

    /**
     * 还车id
     */
    private Long id;

    /**
     * 订单编号
     */
    private Long orderPk;

    /**
     *  是否有寻车费，0否，1是
     */
    private Integer isFindCost;

    /**
     * 商户人员id
     */
    private Long systemUserId;

    /**
     * 1 有损耗  2 没有损耗
     */
    private Integer hasLoss;

    /**
     * 损耗照片
     */
    private List<String> lossPic;

    /**
     * 1 通过 2拒绝
     */
    private Integer status;

    /**
     * 拒绝原因
     */
    private String reason;

    /**
     * 已损坏配件
     */
    private List<PartsInfo> partsInfos;

    @Data
    public static class PartsInfo {
        /**
         * 型号id
         */
        private Long modelId;

        /**
         * 数量
         */
        private Integer num;

    }
}
