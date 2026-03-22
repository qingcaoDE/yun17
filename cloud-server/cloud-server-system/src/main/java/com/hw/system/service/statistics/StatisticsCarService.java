package com.hw.system.service.statistics;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hw.common.core.web.entity.Response;
import com.hw.common.core.entity.common.StatisticsCar;

/**
 * @Description (车辆各状态数据统计service)
 * @PackageName com.hw.statistics.service
 * @Classname StatisticsCarService
 * @Author hewen
 * @Date 2022/11/22 11:38
 */
public interface StatisticsCarService extends IService<StatisticsCar> {

    /**
     * @Description (获取对应车行下的车辆各状态数据统计)
     * @Date 2022/11/25 9:13
     * @param merchantsId
     * @Return com.hw.entity.MyResponse
     * @Throws
     * @Author hewen
     */
    Response getStatus(Long merchantsId);

}
