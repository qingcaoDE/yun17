package com.hw.system.vo.device;

import com.hw.common.core.entity.common.UserDeviceRecord;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * @Description 用户车辆使用记录VO
 * @PackageName com.hw.system.vo.device
 * @Classname UserDeviceRecordVO
 * @Author hewen
 * @Date 2023/8/17 9:45
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class UserDeviceRecordVO extends UserDeviceRecord implements Serializable {

	private static final long serialVersionUID = -6789777772517088203L;

	/**
	 * 业务员
	 */
	private Long salesman;

	/**
	 * 商户id
	 */
	private Long merchantsPk;

	/**
	 * 套餐类型  1：长租，2：短租，3：分期购，4：全款购
	 */
	private Integer packageType;

}
