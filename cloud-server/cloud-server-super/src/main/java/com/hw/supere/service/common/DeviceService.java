package com.hw.supere.service.common;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hw.common.core.entity.common.Device;
import com.hw.common.core.req.device.DeviceListReq;
import com.hw.common.core.vo.device.DeviceVo;

/**
 * @author caineng
 * @since 2022-05-23 16:45:16
 */
public interface DeviceService extends IService<Device> {

	//查询数据分页列表
	IPage<DeviceVo> getList(DeviceListReq req);

}

