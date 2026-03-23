package com.hw.common.core.vo.user;

import com.hw.common.core.entity.common.UserOrderInstalment;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * description:
 * author:dyx
 * date:2023/1/5 10:38
 **/
@EqualsAndHashCode(callSuper = true)
@Data
public class UserOrderInstalmentVo extends UserOrderInstalment {

    private String orderStatus;

    /**
     * 付款期数
     */
    private Integer serialNum;

    private Integer itemType;
}
