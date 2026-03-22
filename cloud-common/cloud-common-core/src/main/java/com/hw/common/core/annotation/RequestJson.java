package com.hw.common.core.annotation;

import jakarta.validation.constraints.NotNull;
import org.springframework.web.bind.annotation.ValueConstants;

import java.lang.annotation.*;


/**
 * @Description (接口适应from-data与json两方式的注解)
 * @Classname RequestJson
 * @Author hewen
 * @Date 2022/11/22 13:43
 */
@Target(ElementType.PARAMETER)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RequestJson {

    /**
     * 参数名称,必填 java17，spring boot6x中已经移除LocalVariableTableParameterNameDiscoverer获取参数名称的方法
     */
    @NotNull String value();

    /**
     * 参数是否是必填的，默认false，可以设置为true
     */
    boolean required() default false;

    /**
     * 当请求参数值为空或者不存在时用作回退的默认值
     */
    String defaultValue() default ValueConstants.DEFAULT_NONE;

    /**
     * 对于数组类型的长度需求限制 默认为1
     */
    int needLength() default 1;

    /**
     * 最小值
     */
    int min() default Integer.MIN_VALUE;

    /**
     * 最大值
     */
    int max() default Integer.MIN_VALUE;

}
