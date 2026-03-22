package com.hw.common.core.dto;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;


@Setter
@Getter
public class FreeOrderMsg implements Serializable {

    private static final long serialVersionUID = -9028528610759498532L;

    /**
     * 1 损耗 2 租金 3 逾期 4 周期租金 5 寻找费 6 违章 7 违章服务费 8 微信期数
     */

    public static final int ITEM_TYPE_LOSS = 1;

    public static final int ITEM_TYPE_RENT = 2;

    public static final int ITEM_TYPE_ARREARS = 3;

    public static final int ITEM_TYPE_PERIOD = 4;

    public static final int ITEM_TYPE_FIND = 5;

    public static final int ITEM_TYPE_TRAFFIC = 6;

    public static final int ITEM_TYPE_TRAFFIC_SERVICE = 7;

    public static final int ITEM_TYPE_NO_PERIOD = 8;

    private Long itemId;

    private Integer itemType;

    private Long orderId;

    private Long salesmanId;

    /**
     * 操作人
     */
    private Long operator;

    /**
     * 免单原因
     */
    private String reason;

    //扩展信息
    private String extendParameter;

    @Override
    public String toString() {
        return "FreeOrderMsg{" +
                "itemId=" + itemId +
                ", itemType=" + itemType +
                ", orderId=" + orderId +
                '}';
    }
}
