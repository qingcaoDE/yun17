package com.hw.common.core.utils.bean;

import cn.hutool.core.convert.Convert;
import com.hw.common.core.constants.RedisConstant;
import com.hw.common.core.constants.entity.PublicConstants;
import com.hw.common.core.entity.common.SystemUser;
import com.hw.common.core.exception.PreAuthorizeException;
import lombok.SneakyThrows;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import jakarta.servlet.http.HttpServletRequest;

/**
 * 权限获取工具类
 *
 * @author Jinc
 */
public class SecurityUtils {

	/**
	 * 获取用户
	 */
	public static String getUsername() {
		String username = ServletUtils.getRequest().getHeader(RedisConstant.DETAILS_USERNAME);
		return ServletUtils.urlDecode(username);
	}

	/**
	 * 获取用户ID
	 */
	public static Long getUserId() {
		return Convert.toLong(getUserIdToString());
	}

	@SneakyThrows
	public static String getUserIdToString() {
		String userId = ServletUtils.getRequest().getHeader(RedisConstant.DETAILS_USER_ID);
//        if (StringUtils.isBlank(userId)) {
//            throw new AuthException("未获取到用户信息");
//        }
		return userId;
	}

	/**
	 * 获取请求token
	 */
	public static String getToken() {
		return getToken(ServletUtils.getRequest());
	}

	/**
	 * 根据request获取请求token
	 */
	public static String getToken(HttpServletRequest request) {
		String token = request.getHeader(RedisConstant.HEADER);
		if (StringUtils.isNotEmpty(token) && token.startsWith(RedisConstant.TOKEN_PREFIX)) {
			token = token.replace(RedisConstant.TOKEN_PREFIX, "");
		}
		return token;
	}

	/**
	 * 获取账号的平台类型
	 * @return
	 */
	public static Integer getPlatformType() {
		String platformType = ServletUtils.getRequest().getHeader(RedisConstant.DETAILS_PLATFORM_TYPE);
		if (StringUtils.isBlank(platformType)) {
			return -1;
		} else {
			return Integer.valueOf(platformType);
		}
	}

	/**
	 * 获取账号类型
	 * @return
	 */
	public static Integer getType() {
		String type = ServletUtils.getRequest().getHeader(RedisConstant.DETAILS_TYPE);
		if (StringUtils.isBlank(type)) {
			return -1;
		} else {
			return Integer.valueOf(type);
		}
	}

	/**
	 * 获取账号的商户
	 * @return
	 */
	public static Long getMerchantsId() {
		String merchantsId = ServletUtils.getRequest().getHeader(RedisConstant.DETAILS_MERCHANTS_ID);
		if (StringUtils.isBlank(merchantsId)) {
			return -1L;
		} else {
			return Long.valueOf(merchantsId);
		}
	}

	/**
	 * 断言为管理员
	 */
	@SneakyThrows
	public static void assertionSupere() {
		if (!isSupere()) {
			noPower();
		}
	}

	/**
	 * 是否为管理员
	 */
	public static boolean isSupere() {
		Integer platformType = getPlatformType();
		return platformType != null && platformType.equals(PublicConstants.PLATFORMTYPE_SUPER);
	}

	/**
	 * 断言为商户
	 */
	@SneakyThrows
	public static void assertionMerchants() {
		if (!isMerchants()) {
			noPower();
		}
	}

	/**
	 * 是否为商户
	 */
	public static boolean isMerchants() {
		Integer platformType = getPlatformType();
		return platformType != null && platformType.equals(PublicConstants.PLATFORMTYPE_MERCHANTS);
	}

	/**
	 * 是否为商户主账号
	 */
	public static boolean isMerchantsMainAccount() {
		Integer type = getType();
		boolean isMain = type != null && type.equals(SystemUser.MAIN_ACCOUNT);
		return isMerchants() && isMain;
	}

	/**
	 * 是商户子账号
	 */
	public static boolean isMerchantsChildrenAccount() {
		return isMerchants() && !isMerchantsMainAccount();
	}

	/**
	 * 是管理员或者商户
	 * @return
	 */
	public static boolean isSupereOrMerchants() {
		return isSupere() || isMerchants();
	}

	/**
	 * 断言管理员或者商户
	 */
	@SneakyThrows
	public static void assertionSupereOrMerchants() {
		if (!isSupereOrMerchants()) {
			noPower();
		}
	}

	private static void noPower() {
		throw new PreAuthorizeException("您无权操作");
	}

	/**
	 * 生成BCryptPasswordEncoder密码
	 *
	 * @param password 密码
	 * @return 加密字符串
	 */
	public static String encryptPassword(String password) {
		BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
		return passwordEncoder.encode(password);
	}

	/**
	 * 判断密码是否相同
	 *
	 * @param rawPassword 真实密码
	 * @param encodedPassword 加密后字符
	 * @return 结果
	 */
	public static boolean matchesPassword(String rawPassword, String encodedPassword) {
		BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
		return passwordEncoder.matches(rawPassword, encodedPassword);
	}

	public static void main(String[] args) {
		String encode = encryptPassword("admin123");
		System.out.println(encode);
		boolean matches = matchesPassword("admin123",
				"$2a$10$hdHLKu37kf.lmPPvvf2OAuNq0F8kV5act4fub8Tgjr7dMeO6IYxou");
		System.out.println(matches);
	}

}
