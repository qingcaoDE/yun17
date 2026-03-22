package com.hw.system.handler;

import com.hw.common.redis.service.RedisService;
import com.hw.common.security.handler.BaseExceptionHandler;
import com.hw.common.core.web.entity.Response;
import com.hw.common.core.configure.SpringUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.UnexpectedRollbackException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @ProjectName GlobalExceptionHandler
 * @author bicycle
 * @version 1.0.0
 * @Description 
 * @createTime 2021/4/3 0003 21:26
 */
@RestControllerAdvice
@Order(value = Ordered.HIGHEST_PRECEDENCE)
@Slf4j
public class GlobalExceptionHandler extends BaseExceptionHandler {

    @ExceptionHandler(UnexpectedRollbackException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Response handleException(UnexpectedRollbackException e) {
        log.error("事务回滚", e);
        String key = Thread.currentThread().getId() + "_errMsg_money_not_enough";
        RedisService redisService = SpringUtils.getBean(RedisService.class);
        String errMsg = (String) redisService.get(key);
        if (StringUtils.isNotBlank(errMsg)) {
            redisService.del(key);
        }
        return new Response().failMessage(StringUtils.isBlank(errMsg) ? "系统内部异常" : errMsg);
    }
}