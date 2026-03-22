package com.hw.common.security.aspect;

import com.hw.common.redis.service.RedisService;
import com.hw.common.security.annotation.PreAuthorize;
import com.hw.common.security.service.TokenService;
import com.hw.common.core.exception.PreAuthorizeException;
import com.hw.common.core.utils.bean.SecurityUtils;
import com.hw.common.core.vo.system.LoginUser;
import org.apache.commons.lang3.StringUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.PatternMatchUtils;

import jakarta.annotation.Resource;
import java.lang.reflect.Method;
import java.util.Collection;

/**
 * @Description (自定义权限实现)
 * @PackageName com.hw.common.security.aspect
 * @Classname PreAuthorizeAspect
 * @Author hewen
 * @Date 2022/12/10 10:45
 */
@Aspect
@Component
public class PreAuthorizeAspect {

	@Resource
	private TokenService tokenService;

	@Resource
	private RedisService redisService;

	/** 所有权限标识 */
	private static final String ALL_PERMISSION = "*";

	/** 管理员角色权限标识 */
	private static final String SUPER_ADMIN = "admin";

	/** 数组为0时 */
	private static final Integer ARRAY_EMPTY = 0;

	@Around("@annotation(com.hw.common.security.annotation.PreAuthorize)")
	public Object around(ProceedingJoinPoint point) throws Throwable {
		Signature signature = point.getSignature();
		MethodSignature methodSignature = (MethodSignature) signature;
		Method method = methodSignature.getMethod();
		PreAuthorize annotation = method.getAnnotation(PreAuthorize.class);
		if (annotation == null) {
			return point.proceed();
		}

		if (StringUtils.isNotBlank(annotation.hasPermi())) {
			if (hasPermi(annotation.hasPermi())) {
				return point.proceed();
			}
			throw new PreAuthorizeException();
		} else if (StringUtils.isNotBlank(annotation.lacksPermi())) {
			if (lacksPermi(annotation.lacksPermi())) {
				return point.proceed();
			}
			throw new PreAuthorizeException();
		} else if (ARRAY_EMPTY < annotation.hasAnyPermi().length) {
			if (hasAnyPermi(annotation.hasAnyPermi())) {
				return point.proceed();
			}
			throw new PreAuthorizeException();
		} else if (StringUtils.isNotBlank(annotation.hasRole())) {
			if (hasRole(annotation.hasRole())) {
				return point.proceed();
			}
			throw new PreAuthorizeException();
		} else if (StringUtils.isNotBlank(annotation.lacksRole())) {
			if (lacksRole(annotation.lacksRole())) {
				return point.proceed();
			}
			throw new PreAuthorizeException();
		} else if (ARRAY_EMPTY < annotation.hasAnyRoles().length) {
			if (hasAnyRoles(annotation.hasAnyRoles())) {
				return point.proceed();
			}
			throw new PreAuthorizeException();
		}

		return point.proceed();
	}

	/**
	 * 验证用户是否具备某权限
	 *
	 * @param permission 权限字符串
	 * @return 用户是否具备某权限
	 */
	public boolean hasPermi(String permission) {
		LoginUser userInfo = getLoginUser();
		if (userInfo == null || CollectionUtils.isEmpty(userInfo.getPermissions())) {
			return false;
		}
		return hasPermissions(userInfo.getPermissions(), permission);
	}

	/**
	 * 验证用户是否不具备某权限，与 hasPermi逻辑相反
	 *
	 * @param permission 权限字符串
	 * @return 用户是否不具备某权限
	 */
	public boolean lacksPermi(String permission) {
		return !hasPermi(permission);
	}

	/**
	 * 验证用户是否具有以下任意一个权限
	 *
	 * @param permissions 权限列表
	 * @return 用户是否具有以下任意一个权限
	 */
	public boolean hasAnyPermi(String[] permissions) {
		LoginUser userInfo = getLoginUser();
		if (userInfo == null || CollectionUtils.isEmpty(userInfo.getPermissions())) {
			return false;
		}
		Collection<String> authorities = userInfo.getPermissions();
		for (String permission : permissions) {
			if (permission != null && hasPermissions(authorities, permission)) {
				return true;
			}
		}
		return false;
	}

	/**
	 * 判断用户是否拥有某个角色
	 *
	 * @param role 角色字符串
	 * @return 用户是否具备某角色
	 */
	public boolean hasRole(String role) {
		LoginUser userInfo = getLoginUser();
		if (userInfo == null || CollectionUtils.isEmpty(userInfo.getRoles())) {
			return false;
		}
		for (String roleKey : userInfo.getRoles()) {
			if (SUPER_ADMIN.equals(roleKey) || roleKey.equals(role)) {
				return true;
			}
		}
		return false;
	}

	/**
	 * 验证用户是否不具备某角色，与 isRole逻辑相反。
	 *
	 * @param role 角色名称
	 * @return 用户是否不具备某角色
	 */
	public boolean lacksRole(String role) {
		return !hasRole(role);
	}

	/**
	 * 验证用户是否具有以下任意一个角色
	 *
	 * @param roles 角色列表
	 * @return 用户是否具有以下任意一个角色
	 */
	public boolean hasAnyRoles(String[] roles) {
		LoginUser userInfo = getLoginUser();
		if (userInfo == null || CollectionUtils.isEmpty(userInfo.getRoles())) {
			return false;
		}
		for (String role : roles) {
			if (hasRole(role)) {
				return true;
			}
		}
		return false;
	}

	/**
	 * 判断是否包含权限
	 *
	 * @param authorities 权限列表
	 * @param permission 权限字符串
	 * @return 用户是否具备某权限
	 */
	private boolean hasPermissions(Collection<String> authorities, String permission) {
		return authorities.stream().filter(StringUtils::isNotBlank)
				.anyMatch(x -> ALL_PERMISSION.contains(x) || PatternMatchUtils.simpleMatch(permission, x));
	}

	/**
	 * 获取用户身份信息
	 *
	 * @return 用户信息
	 */
	public LoginUser getLoginUser() {
		// 获取请求携带的令牌
		String token = SecurityUtils.getToken();
		if (StringUtils.isNotEmpty(token)) {
			String userKey = tokenService.getTokenKey(token);
			return redisService.getCacheObject(userKey);
		}
		return null;
	}

}
