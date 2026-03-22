package com.hw.system.util.device;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.hw.common.core.configure.SpringUtils;
import com.hw.common.core.entity.common.Device;
import com.hw.common.core.entity.common.DeviceSn;
import com.hw.common.redis.service.RedisService;

import java.util.Date;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * description: 车辆管理工具类
 * author:dyx
 * date:2023/2/2 11:57
 **/
public final class DeviceUtil {

	/**
	 * 设置车辆编号
	 * @param device 车辆信息
	 */
	public static void setDeviceSn(Device device) {
		RedisService redisService = SpringUtils.getBean(RedisService.class);
		// 使用分布式锁
		String key = "device_add_deviceSn_lock";
		String uuid = UUID.randomUUID().toString();
		boolean lock = false;
		for (int i = 0; i < 3; i++) {
			lock = redisService.lock(key, uuid, 3, TimeUnit.SECONDS);
			if (lock) {
				break;
			} else {
				try {
					Thread.sleep(1L);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}
		// 获取锁失败
		if (!lock) {
			return;
		}
		try {
			String deviceSn = null;
			while (true) {
				LambdaQueryWrapper<DeviceSn> wrapper = new LambdaQueryWrapper<>();
				wrapper.eq(DeviceSn::getStatus, DeviceSn.UN_USE);
				wrapper.orderByAsc(DeviceSn::getDeviceSn);
				wrapper.last("limit 1");
				// 后台生成车辆编号-5位
				//校验车辆编号是否重复
				// 更新状态
				UpdateWrapper<DeviceSn> updateWrapper = new UpdateWrapper<>();
				updateWrapper.set("status", DeviceSn.USE);
				updateWrapper.set("update_time", new Date());
			}
		} finally {
			redisService.unlock(key, uuid, 0, TimeUnit.SECONDS);
		}
	}

	public static void setSerialNo(Device device) {
		RedisService redisService = SpringUtils.getBean(RedisService.class);
		// 需要分布式锁
		String key = "serialNo_lock_" + device.getMerchantsPk();
		String uuid = UUID.randomUUID().toString();
		boolean lock = false;
		while (!lock) {
			lock = redisService.lock(key, uuid, 5, TimeUnit.SECONDS);
			if (lock) {
				// 查找当前最大的数据
				try {
					QueryWrapper<Device> wrapper = new QueryWrapper<>();
					wrapper.select("max(serial_no) as serialNo");
					wrapper.eq("merchants_pk", device.getMerchantsPk());
					int serialNo = 1;
					device.setSerialNo(serialNo);
				} finally {
					redisService.unlock(key, uuid);
				}
			} else {
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}
	}

}
