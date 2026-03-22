package com.hw.common.core.vo.order;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @Description 逾期历史记录vo
 * @PackageName com.hw.core.vo.order
 * @Classname UserOrderOverdueHistoryVO
 * @Author hewen
 * @Date 2023/8/21 15:15
 */
@Data
public class UserOrderOverdueHistoryVO implements Serializable {

	private static final long serialVersionUID = -2569283505777123810L;

	private Long id;

	/**
	 * 商户id
	 */
	private Long merchantsPk;

	/**
	 * 订单id
	 */
	private Long orderPk;

	/**
	 * 用户id
	 */
	private Long userPk;

	/**
	 * 车辆id
	 */
	private Long devicePk;

	/**
	 * 车辆编号
	 */
	private String deviceSn;

	/**
	 * 停止原因
	 */
	private String reason;

	/**
	 * 逾期天数
	 */
	private Integer days;

	/**
	 * 套餐详情
	 */
	private String packageInfoJson;

	/**
	 * 1 车辆 2 电池
	 */
	private Integer useType;

	/**
	 * 1 支付宝 2 微信
	 */
	private Integer channel;

	/**
	 * 套餐类型
	 */
	private Integer packageType;

	/**
	 * 创建时间
	 */
	private Date createTime;

	/**
	 * 业务员
	 */
	private Long salesman;

}
