package com.hw.common.core.configure;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * @Description (lettuce连接池校验)
 * @PackageName com.hw.configure
 * @Classname LettuceConnectionValidConfig
 * @Author hewen
 * @Date 2023/1/16 11:00
 */
@Slf4j
public class LettuceConnectionValidConfig implements InitializingBean {

    @Resource
    private RedisConnectionFactory redisConnectionFactory;

    @Scheduled(cron="0/5 * * * * ?")
    public void task() {
        if (redisConnectionFactory instanceof LettuceConnectionFactory) {
            LettuceConnectionFactory c = (LettuceConnectionFactory) redisConnectionFactory;
            c.validateConnection();
        }
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        if (redisConnectionFactory instanceof LettuceConnectionFactory) {
            LettuceConnectionFactory c = (LettuceConnectionFactory) redisConnectionFactory;
            c.setValidateConnection(true);
        }
    }

}
