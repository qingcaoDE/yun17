package com.hw.system.api.factory;


import com.hw.common.core.web.entity.Response;
import com.hw.system.api.RemoteLogService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

/**
 * @Description (日志服务降级处理)
 * @PackageName com.jiulai.system.api.factory
 * @Classname RemoteLogFallbackFactory
 * @Author hewen
 * @Date 2022/11/24 9:56
 */
@Component
public class RemoteLogFallbackFactory implements FallbackFactory<RemoteLogService> {

    private static final Logger log = LoggerFactory.getLogger(RemoteLogFallbackFactory.class);

    @Override
    public RemoteLogService create(Throwable throwable) {
        throwable.printStackTrace();
        log.error("日志服务调用失败:{}", throwable.getMessage());
        return new RemoteLogService() {

            @Override
            public Response saveLog(String te) {
                return null;
            }

        };

    }
}
