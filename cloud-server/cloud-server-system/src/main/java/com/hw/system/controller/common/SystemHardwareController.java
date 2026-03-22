package com.hw.system.controller.common;

import com.hw.common.core.web.entity.Response;
import com.hw.system.service.monitor.SystemHardwareServer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @ProjectName SystemHardwareController
 * @author bicycle
 * @version 1.0.0
 * @Description 监控服务
 * @createTime 2021/4/3 0003 21:00
 */
@Slf4j
@Validated
@RestController
@RequestMapping("monitorServer")
public class SystemHardwareController {

    /**
     * @title systemHardware
     * @description systemHardware
     * @author bicycle
     * @updateTime 2021/4/3 0003 21:00
     */
    @GetMapping("/systemHardware")
    public Response systemHardware() throws Exception {
        SystemHardwareServer server = new SystemHardwareServer();
        server.copyTo();
        return new Response().successData(server);
    }


}
