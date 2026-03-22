package com.hw.common.security.feign;

import feign.RequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Description (Feign 配置注册)
 * @PackageName com.hw.common.security.feign
 * @Classname FeignAutoConfiguration
 * @Author hewen
 * @Date 2022/12/10 10:45
 */
@Configuration
public class FeignAutoConfiguration {

    @Bean
    public RequestInterceptor requestInterceptor() {
        return new FeignRequestInterceptor();
    }
}
