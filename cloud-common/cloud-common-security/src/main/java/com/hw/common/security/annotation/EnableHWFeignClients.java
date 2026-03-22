package com.hw.common.security.annotation;

import org.springframework.cloud.openfeign.EnableFeignClients;

import java.lang.annotation.*;

/**
 * @Description (自定义feign注解 添加basePackages路径)
 * @PackageName com.hw.common.security.annotation
 * @Classname EnablehwFeignClients
 * @Author hewen
 * @Date 2022/12/10 10:45
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@EnableFeignClients
public @interface EnableHWFeignClients {

    String[] value() default {};

    String[] basePackages() default { "com.hw" };

    Class<?>[] basePackageClasses() default {};

    Class<?>[] defaultConfiguration() default {};

    Class<?>[] clients() default {};
}
