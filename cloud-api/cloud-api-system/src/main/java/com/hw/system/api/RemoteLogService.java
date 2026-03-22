package com.hw.system.api;

import com.hw.common.core.web.entity.Response;
import com.hw.common.core.constants.ServerConstant;
import com.hw.system.api.factory.RemoteLogFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @Description (描述)
 * @PackageName com.jiulai.system.api
 * @Classname RemoteLogService
 * @Author hewen
 * @Date 2022/11/24 9:56
 */
@FeignClient(contextId = "remoteLogService", value = ServerConstant.HW_SERVER_SYSTEM, fallbackFactory = RemoteLogFallbackFactory.class)
public interface RemoteLogService {

    @PostMapping("/saveLog")
    Response saveLog(@RequestParam("te") String te);

}
