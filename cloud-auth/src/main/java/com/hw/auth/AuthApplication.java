package com.hw.auth;

import com.hw.common.security.annotation.EnableCustomConfig;
import com.hw.common.security.annotation.EnableHWFeignClients;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@Slf4j
@EnableCustomConfig
@EnableHWFeignClients
@SpringBootApplication
@EnableScheduling
@ComponentScan({"com.hw.auth", "com.hw.common.core.configure"})
public class AuthApplication {

    public static void main(String[] args) {
        try {
            SpringApplication.run(AuthApplication.class, args);
            log.info("认证模块启动成功 ～(￣▽￣～)(～￣▽￣)～");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}