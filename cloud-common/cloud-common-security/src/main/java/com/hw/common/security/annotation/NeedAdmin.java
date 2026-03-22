package com.hw.common.security.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @Description 管理员注解 在超管和商户都不指定的情况下两种情况都可以进入
 * @PackageName com.hw.common.security.annotation
 * @Classname needAdmin
 * @Author hewen
 * @Date 2023/7/13 15:50
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface NeedAdmin {

    /**
     * 超管
     */
    boolean supere() default false;

    /**
     * 商户
     */
    boolean merchants() default false;

}
