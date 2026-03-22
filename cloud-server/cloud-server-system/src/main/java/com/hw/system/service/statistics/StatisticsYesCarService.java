package com.hw.system.service.statistics;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hw.common.core.web.entity.Response;
import com.hw.common.core.entity.common.StatisticsYesCar;

/**
 * @Description (昨日车辆数据统计service)
 * @PackageName com.hw.statistics.service
 * @Classname StatisticsYesCarService
 * @Author hewen
 * @Date 2022/11/22 11:52
 */
public interface StatisticsYesCarService extends IService<StatisticsYesCar> {

    /**
     * @Description (获取对应车行下的昨日车辆数据统计)
     * @Date 2022/11/23 10:01
     * @param merchantsId
     * @Return com.hw.entity.MyResponse
     * @Throws
     * @Author hewen
     */
    Response get(Long merchantsId);

}
