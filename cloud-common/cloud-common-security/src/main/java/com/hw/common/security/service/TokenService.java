package com.hw.common.security.service;

import cn.hutool.core.util.IdUtil;
import com.hw.common.core.constants.RedisConstant;
import com.hw.common.core.entity.common.SystemUser;
import com.hw.common.redis.service.RedisService;
import com.hw.common.core.utils.bean.StringUtils;
import com.hw.common.core.utils.http.IpUtils;
import com.hw.common.core.vo.system.LoginUser;
import org.springframework.beans.BeanUtils;
import org.springframework.scheduling.annotation.Async;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Description (token验证处理)
 * @PackageName com.hw.common.security.service
 * @Classname TokenService
 * @Author hewen
 * @Date 2022/12/10 10:45
 */
public class TokenService {

	@Resource
	private RedisService redisService;

	public Map<String, Object> createToken(SystemUser loginUser, String type) {
		LoginUser user = new LoginUser();
		BeanUtils.copyProperties(loginUser, user);
		return createToken(user, type);
	}

	/**
	 * 创建令牌
	 */
	public Map<String, Object> createToken(LoginUser loginUser, String type) {
		// 生成token
		String token = IdUtil.fastSimpleUUID();
		loginUser.setToken(token);
		loginUser.setIpAddr(IpUtils.getIpAddr());
		synchronized (loginUser.getId()) {
			if (RedisConstant.WEB.equals(type)) {
				deleteLastLogin(RedisConstant.LOGIN_USER_WEB_KEY, loginUser.getId(), RedisConstant.LOGIN_TOKEN_WEB_KEY);
			} else {
				deleteLastLogin(RedisConstant.LOGIN_USER_APP_KEY, loginUser.getId(), RedisConstant.LOGIN_TOKEN_APP_KEY);
			}
			// 保存或更新用户token
			Map<String, Object> map = new HashMap<>(2);
			map.put("access_token", token);
			map.put("expires_in", RedisConstant.EXPIRE_TIME);
			if (RedisConstant.WEB.equals(type)) {
				redisService.setCacheObject(RedisConstant.LOGIN_TOKEN_WEB_KEY + token, loginUser, RedisConstant.EXPIRE_TIME);
				redisService.setCacheObject(RedisConstant.LOGIN_USER_WEB_KEY + loginUser.getId(), token, RedisConstant.EXPIRE_TIME);
			} else {
				redisService.setCacheObject(RedisConstant.LOGIN_TOKEN_APP_KEY + token, loginUser, RedisConstant.EXPIRE_TIME);
				redisService.setCacheObject(RedisConstant.LOGIN_USER_APP_KEY + loginUser.getId(), token, RedisConstant.EXPIRE_TIME);
			}
			return map;
		}
	}

	/**
	 * @Description (清除上次登录token)
	 * @Date 2022/1/17 15:11
	 * @param loginUserKey
	 * @param userid
	 * @param loginTokenKey
	 * @Return void
	 * @Throws
	 * @Author hewen
	 */
	private void deleteLastLogin(String loginUserKey, String userid, String loginTokenKey) {
		String token = redisService.getCacheObject(loginUserKey + userid);
		if (token != null) {
			redisService.deleteObject(loginTokenKey + token);
			redisService.deleteObject(loginUserKey + userid);
		}
	}

	/**
	 * 设置用户身份信息
	 */
	public void setLoginUser(SystemUser loginUser) {
		if (StringUtils.isNotNull(loginUser) && StringUtils.isNotEmpty(loginUser.getArea())) {
			refreshToken(loginUser);
		}
	}

	/**
	 * 刷新令牌有效期
	 *
	 * @param loginUser 登录信息
	 */
	public void refreshToken(SystemUser loginUser) {
		// 根据uuid将loginUser缓存
		String tokenKey = getTokenKey(loginUser.getArea());
		redisService.setCacheObject(tokenKey, loginUser, RedisConstant.EXPIRE_TIME);
		String userKey = getUserKey(loginUser.getId(), loginUser.getArea());
		redisService.setCacheObject(userKey, loginUser.getArea(), RedisConstant.EXPIRE_TIME);
	}

	/**
	 * @Description (获取用户tokenkey)
	 * @Date 2022/1/17 15:01
	 * @param token
	 * @Return java.lang.String
	 * @Throws
	 * @Author hewen
	 */
	public String getTokenKey(String token) {
		LoginUser userWeb = redisService.getCacheObject(RedisConstant.LOGIN_TOKEN_WEB_KEY + token);
		if (userWeb != null) {
			return RedisConstant.LOGIN_TOKEN_WEB_KEY + token;
		}
		LoginUser userApp = redisService.getCacheObject(RedisConstant.LOGIN_TOKEN_APP_KEY + token);
		if (userApp != null) {
			return RedisConstant.LOGIN_TOKEN_APP_KEY + token;
		}
		return RedisConstant.LOGIN_TOKEN_WEB_KEY + token;
	}

	/**
	 * @Description (获取用户key)
	 * @Date 2022/1/17 15:01
	 * @param userId
	 * @param token
	 * @Return java.lang.String
	 * @Throws
	 * @Author hewen
	 */
	public String getUserKey(Long userId, String token) {
		String userToken = redisService.getCacheObject(RedisConstant.LOGIN_USER_WEB_KEY + userId);
		if (userToken != null && userToken.equals(token)) {
			return RedisConstant.LOGIN_USER_WEB_KEY + userId;
		}
		userToken = redisService.getCacheObject(RedisConstant.LOGIN_USER_APP_KEY + userId);
		if (userToken != null && userToken.equals(token)) {
			return RedisConstant.LOGIN_USER_APP_KEY + userId;
		}
		return RedisConstant.LOGIN_USER_WEB_KEY + userId;
	}

	/**
	 * @Description (获取用户所有key)
	 * @Date 2022/1/17 15:01
	 * @param userId
	 * @Return java.lang.String
	 * @Throws
	 * @Author hewen
	 */
	public List<String> getUserAllKey(Long userId) {
		List<String> userKey = new ArrayList<>();
		String userToken = redisService.getCacheObject(RedisConstant.LOGIN_USER_WEB_KEY + userId);
		if (userToken != null) {
			userKey.add(userToken);
		}
		String userToken2 = redisService.getCacheObject(RedisConstant.LOGIN_USER_APP_KEY + userId);
		if (userToken2 != null) {
			userKey.add(userToken2);
		}
		return userKey;
	}

	/**
	 * @Description 异步token清除下线
	 * @Date 2023/5/6 14:35
	 * @param userIdList
	 * @Return void
	 * @Throws
	 * @Author hewen
	 */
	@Async
	public void exit(List<Long> userIdList) {
		for (Long userId : userIdList) {
			List<String> tokens = getUserAllKey(userId);
			for (String token : tokens) {
				String tokenKey = getTokenKey(token);
				redisService.del(tokenKey);
				String userKey = getUserKey(userId, token);
				redisService.del(userKey);
			}
		}
	}

	public void delLoginUser(String token, Long userId) {
		if (StringUtils.isNotEmpty(token)) {
			String tokenKey = getTokenKey(token);
			redisService.deleteObject(tokenKey);
			String userKey = getUserKey(userId, token);
			redisService.deleteObject(userKey);
		}
	}

}
