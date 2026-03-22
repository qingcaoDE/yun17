package com.hw.system.vo.order;

import com.hw.common.core.entity.common.OrderCost;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Description 欠费vo
 * @PackageName com.hw.system.vo.order
 * @Classname OrderCostVO
 * @Author hewen
 * @Date 2023/8/23 17:05
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class OrderCostVO extends OrderCost {

	private static final long serialVersionUID = 7280208221301613446L;

	/**
	 * 业务员
	 */
	private Long salesman;

}
