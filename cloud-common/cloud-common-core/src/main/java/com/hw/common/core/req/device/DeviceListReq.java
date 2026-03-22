package com.hw.common.core.req.device;

import com.hw.common.core.req.PageReq;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Description 超管车辆列表req
 * @PackageName com.hw.core.req.device
 * @Classname DeviceListReq
 * @Author hewen
 * @Date 2023/8/28 10:04
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DeviceListReq extends PageReq {

	private static final long serialVersionUID = 3988333779568544336L;

	private Long devicePk;

	private Long merchantsPk;

	//用户群体
	private Long userGroupPk;

	//开关锁状态 1开 2关
	private Integer eqStatus;

	//状态：1：可用，2：删除，3：报废，4：丢失，5：扣押， 6：冻结 7 出售 8 出租 9 分期购
	private Integer status;

	//使用状态 0 未使用 1 使用中 2 锁定
	private Integer useStatus;

	//限速状态 0不限速 1限速
	private Integer speedLimitStatus;

	//imei号
	private String imei;

	//车辆编号
	private String deviceSn;

	//车架号
	private String frameSn;

	//车牌号
	private String plateSn;

	private String likeMerchantsName;

	//所在地
	private String siteName;

	private String startTime;

	private String endTime;

	//车辆拥有者id
	private Long holderId;

	//更新时间段 配合holderId来查询商户运营统计的数据
	private String updateStartTime;

	private String updateEndTime;

	//不知道干啥的
	private String allotCondition;

	/**
	 * 车型名称
	 */
	private String vehicleModelName;

}
