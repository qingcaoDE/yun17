package com.hw.supere.task;

import com.hw.supere.properties.AliRocketProperties;
import com.hw.supere.service.common.DeviceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * description: 锁车
 * author:dyx
 * date:2023/5/9 10:43
 **/
@Component
@Slf4j
public class UnusedLockTask {

    @Autowired
    private DeviceService deviceService;

    @Autowired
    private AliRocketProperties aliRocketProperties;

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
