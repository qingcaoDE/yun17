package com.hw.common.security.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @Description (权限注解)
 * @PackageName com.hw.common.security.annotation
 * @Classname PreAuthorize
 * @Author hewen
 * @Date 2022/12/10 10:45
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface PreAuthorize {

    /**
     * 验证用户是否具备某权限
     */
    String hasPermi() default "";

    /**
     * 验证用户是否不具备某权限，与 hasPermi逻辑相反
     */
    String lacksPermi() default "";

    /**
     * 验证用户是否具有以下任意一个权限
     */
    String[] hasAnyPermi() default {};

    /**
     * 判断用户是否拥有某个角色
     */
    String hasRole() default "";

    /**
     * 验证用户是否不具备某角色，与 isRole逻辑相反
     */
    String lacksRole() default "";

    /**
     * 验证用户是否具有以下任意一个角色
     */
    String[] hasAnyRoles() default {};

}
