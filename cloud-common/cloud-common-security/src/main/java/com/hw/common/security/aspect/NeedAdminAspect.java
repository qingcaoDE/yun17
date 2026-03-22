package com.hw.common.security.aspect;

import com.hw.common.security.annotation.NeedAdmin;
import com.hw.common.core.utils.bean.SecurityUtils;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

/**
 * @Description 需要管理员
 * @PackageName com.hw.common.security.aspect
 * @Classname NeedAdminAspect
 * @Author hewen
 * @Date 2023/7/13 15:53
 */
@Aspect
@Component
public class NeedAdminAspect {

	@Before("@annotation(com.hw.common.security.annotation.NeedAdmin)")
	public void before(JoinPoint point){
		Signature signature = point.getSignature();
		MethodSignature methodSignature = (MethodSignature) signature;
		Method method = methodSignature.getMethod();
		NeedAdmin annotation = method.getAnnotation(NeedAdmin.class);
		if (annotation == null) {
			return;
		}
		if ((annotation.supere() && annotation.merchants()) ||
				(!annotation.supere() && !annotation.merchants())) {
			SecurityUtils.assertionSupereOrMerchants();
		}
		if (annotation.supere()) {
			SecurityUtils.assertionSupere();
		}
		if (annotation.merchants()) {
			SecurityUtils.assertionMerchants();
		}
	}

}
