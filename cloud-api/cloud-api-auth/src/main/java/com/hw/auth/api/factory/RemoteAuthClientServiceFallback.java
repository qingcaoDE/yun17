package com.hw.auth.api.factory;

import com.hw.common.core.web.entity.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import com.hw.auth.api.RemoteAuthClientService;
import org.springframework.util.MultiValueMap;

import java.util.Map;

/**
 * @Description (调用认证后备工厂)
 * @PackageName com.hw.auth.api.factory
 * @Classname RemoteAuthClientServiceFallback
 * @Author hewen
 * @Date 2023/3/17 11:39
 */
@Slf4j
@Component
public class RemoteAuthClientServiceFallback implements FallbackFactory<RemoteAuthClientService> {

    @Override
    public RemoteAuthClientService create(Throwable throwable) {
        throwable.printStackTrace();
        log.error("远程调用auth服务失败:{}", throwable.getMessage());
        return new RemoteAuthClientService() {

            public Response smsCaptcha(String loginName, String key) {
                log.error("call auth service for smsCode failed");
                return new Response().failMessage("系统异常");
            }

            @Override
            public Map<String, String> login(MultiValueMap<String, String> headers, MultiValueMap<String, String> parameters) {
                log.error("call auth service for login failed");
                return null;
            }

            @Override
            public Response logout(MultiValueMap<String, String> headers) {
                log.error("call auth service for logout failed");
                return new Response().failMessage("系统异常");
            }
        };
    }

}
