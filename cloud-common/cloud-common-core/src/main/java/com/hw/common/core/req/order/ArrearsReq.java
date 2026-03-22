package com.hw.common.core.req.order;

import com.hw.common.core.req.PageReq;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * @Description 欠费列表参数
 * @PackageName com.hw.supere.req.order
 * @Classname ArrearsReq
 * @Author hewen
 * @Date 2023/8/10 10:21
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ArrearsReq extends PageReq implements Serializable {

	private static final long serialVersionUID = -8668997527726630520L;

	/**
	 * 用户姓名
	 */
	private String userName;

	/**
	 * 手机号
	 */
	private String userPhone;

	/**
	 * 车辆编号
	 */
	private String deviceSn;

	/**
	 * 0 all  1 损耗 2 逾期 3 分期 4 租金 5 违章 6 寻车
	 */
	private Integer itemType;

	/**
	 * 解绑车辆状态 0、未解绑 1、已解绑
	 */
	private Integer status;

	/**
	 * 商户业务员
	 */
	private String salesman;

	/**
	 * 责任人
	 */
	private String holderName;

	/**
	 * 开始时间 yyyy-mm-dd
	 */
	private String startTime;

	/**
	 * 开始时间 yyyy-mm-dd
	 */
	private String endTime;

	/**
	 * 商户名称
	 */
	private String merchantsName;

	/**
	 * 使用类型 1 车辆 2 电池
	 */
	private Integer useType;

	/**
	 * 还电池状态 1、未还 2、已还
	 */
	private Integer batteryReturn;

	/**
	 * 支付类型 1：支付宝,  2: 微信
	 */
	private Integer payType;

}
