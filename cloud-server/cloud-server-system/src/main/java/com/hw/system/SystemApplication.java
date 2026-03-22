package com.hw.system;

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
@ComponentScan({"com.hw.system", "com.hw.common.core.configure"})
public class SystemApplication {

    public static void main(String[] args) {
        try {
            SpringApplication.run(SystemApplication.class, args);
            log.info("系统模块启动成功 ～(￣▽￣～)(～￣▽￣)～");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
