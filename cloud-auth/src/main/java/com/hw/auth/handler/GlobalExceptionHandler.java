package com.hw.auth.handler;

import com.hw.common.security.handler.BaseExceptionHandler;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @ProjectName GlobalExceptionHandler
 * @author Administrator
 * @version 1.0.0
 * @Description 
 * @createTime 2021/4/3 0003 19:27
 */
@RestControllerAdvice
@Order(value = Ordered.HIGHEST_PRECEDENCE)
public class GlobalExceptionHandler extends BaseExceptionHandler {
}