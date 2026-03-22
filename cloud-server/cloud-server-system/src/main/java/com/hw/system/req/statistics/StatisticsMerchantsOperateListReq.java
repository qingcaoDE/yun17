package com.hw.system.req.statistics;

import com.hw.common.core.req.PageReq;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @Description 商户运营统计列表req
 * @PackageName com.hw.system.req.statistics
 * @Classname StatisticsMerchantsOperateListReq
 * @Author hewen
 * @Date 2023/8/25 10:21
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class StatisticsMerchantsOperateListReq extends PageReq {

	private static final long serialVersionUID = -7793535227453309871L;

	public static final Integer DIMENSION_MERCHANTS = 1;

	public static final Integer DIMENSION_SALESMAN = 2;

	/**
	 * 商户账号类型 1、直营账号  2、代理商 3、普通商户 10 车辆厂家 11、中控厂家
	 */
	private Integer merchantsType;

	private Long merchantsId;

	/**
	 * 商户名称
	 */
	private String merchantsName;

	/**
	 * 业务员名称
	 */
	private String salesmanName;

	/**
	 * 开始时间
	 */
	private String startTime;

	/**
	 * 结束时间
	 */
	private String endTime;

	/**
	 * 查询维度 1、商户 2、业务员
	 */
	private Integer dimension;

	/**
	 * 需要查询的ids集合 在配合分组查询列表时需要使用
	 */
	private List<Long> ids;

}
