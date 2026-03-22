package com.hw.system.controller.statistics;

import com.hw.common.core.annotation.RequestJson;
import com.hw.common.core.web.entity.Response;
import com.hw.system.service.statistics.StatisticsYesCarService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

/**
 * @Description (昨日车辆数据统计控制层)
 * @PackageName com.hw.statistics.controller
 * @Classname StatisticsYesCarcontroller
 * @Author hewen
 * @Date 2022/11/22 13:45
 */
@RestController
@RequestMapping("/statistics/yesCar")
public class StatisticsYesCarController {

    @Resource
    private StatisticsYesCarService statisticsYesCarService;

    /**
     * @Description (获取对应车行下的昨日车辆数据统计)
     * @Date 2022/11/25 9:12
     * @param merchantsId
     * @Return com.hw.entity.MyResponse
     * @Throws
     * @Author hewen
     */
    @PostMapping("/get")
    public Response get(@RequestJson(value = "merchantsId", required = true) long merchantsId) {
        return statisticsYesCarService.get(merchantsId);
    }

}
