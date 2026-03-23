package com.hw.supere.task;

import com.hw.supere.service.common.DeviceService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * description: 锁车
 * author:dyx
 * date:2023/5/9 10:43
 **/
@Component
@Slf4j
public class UnusedLockTask {

	@Resource
	private DeviceService deviceService;

	/**
	 * 闲置车辆每天中午12点锁车，车辆级别更新为商户级别
	 */
//    @Scheduled(cron = "0 0 12 * * ?")
//    @SchedulerLock(name = "lockUnusedDevice", lockAtLeastFor = "30", lockAtMostFor = "300")
	public void lockUnusedDevice() {
		log.info("start lockUnusedDevice");
		// 查询所有闲置车辆
	}

}
