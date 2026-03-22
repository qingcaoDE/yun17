package com.hw.auth.controller;

import com.hw.auth.configure.Md5PasswordEncoder;
import com.hw.auth.manager.UserManager;
import com.hw.auth.service.ValidateCodeService;
import com.hw.common.core.annotation.RequestJson;
import com.hw.common.core.configure.SpringUtils;
import com.hw.common.core.constants.DeleteFlag;
import com.hw.common.core.constants.RedisConstant;
import com.hw.common.core.constants.SmsCodeTypeConstants;
import com.hw.common.core.constants.SysConstants;
import com.hw.common.core.entity.common.LoginRecord;
import com.hw.common.core.entity.common.SystemUser;
import com.hw.common.core.exception.AuthException;
import com.hw.common.core.web.entity.Response;
import com.hw.common.core.utils.datahandle.QueryRequest;
import com.hw.common.core.utils.http.UserAgentGetter;
import com.hw.common.core.vo.system.LoginUser;
import com.hw.common.security.service.TokenService;
import com.hw.system.api.RemoteSmsService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.io.IOException;
import java.security.Principal;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@Slf4j
public class SecurityController {

	@Resource
	private ValidateCodeService validateCodeService;

	@Resource
	private UserManager userManager;

	@Resource
	private RemoteSmsService remoteSmsService;

	@Resource
	private Md5PasswordEncoder md5PasswordEncoder;

	@Resource
	private TokenService tokenService;

	/**
	 * @description 获取验证码
	 * @updateTime 2021/4/3 0003 19:10
	 */
	@GetMapping("captcha")
	public void captcha(HttpServletRequest request, HttpServletResponse response) throws IOException, AuthException {
		validateCodeService.create(request, response);
	}

	/**
	 * 获取短信验证码
	 *
	 * @param request
	 * @return
	 */
	@GetMapping("smsCaptcha")
	public Response smsCaptcha(HttpServletRequest request) {
		QueryRequest queryRequest = new QueryRequest(request);
		LoginUser userInfo = userManager.getUserInfo(queryRequest.getParam("loginName").toString());
		if (userInfo == null) {
			return Response.error("您输入的账户不存在!");
		}
		String phone = userInfo.getPhone();
		if (StringUtils.isEmpty(phone)) {
			return Response.error("该登录用户的手机号为空");
		}
		//发送短信
		String smsCode = RandomStringUtils.randomNumeric(4);
		remoteSmsService.sendAuthValidateSms(queryRequest.getParam("loginName").toString(),
				phone, smsCode, SmsCodeTypeConstants.SMS_TYPE_LOGIN);
		return Response.success("发送验证码成功");
	}

	/**
	 * 获取短信验证码
	 *
	 * @return
	 */
	@PostMapping("getSmsCaptcha")
	public Response getSmsCaptcha(@RequestJson(value = "loginName") String loginName,
	                              @RequestJson(value = "phone", required = true) String phone,
	                              @RequestJson(value = "userType", required = true) int userType,
	                              @RequestJson(value = "codeType", required = true) int codeType) {
		String smsCode = RandomStringUtils.randomNumeric(4);
		String uType;
		switch (userType) {
			case SmsCodeTypeConstants.SYSTEM_USER_TYPE -> uType = SmsCodeTypeConstants.SYSTEM_USER;
			case SmsCodeTypeConstants.T_USER_TYPE -> uType = SmsCodeTypeConstants.T_USER;
			case SmsCodeTypeConstants.T_CHANNEL_TYPE -> uType = SmsCodeTypeConstants.T_CHANNEL;
			default -> {
				return Response.error("用户类型不正确");
			}
		}
		if (StringUtils.isBlank(loginName)) {
			loginName = "";
		}
		remoteSmsService.sendValidateSms(phone, smsCode, codeType, uType, loginName);
		return Response.success("发送验证码成功");
	}

	/**
	 * @Description 登录认证
	 * @param principal
	 * @param parameters
	 * @Date 2023/6/5 17:44
	 * @Return java.util.Map<java.lang.String, java.lang.Object>
	 * @Throws
	 * @Author hewen
	 */
	@PostMapping("/oauth/token")
	public Map<String, Object> postAccessToken(Principal principal,
	                                           @RequestParam Map<String, String> parameters) throws AuthException {
		//todo 密码加密传输
//        String password = parameters.get("password");
//        password = new String(Sm2Util.decrypt(password));
//        parameters.put("password", password);
//        校验参数
		String username = parameters.get("username");
		if (StringUtils.isEmpty(username)) {
			throw new AuthException("账号不能为空");
		}
		String password = parameters.get("password");
		if (StringUtils.isEmpty(password)) {
			throw new AuthException("密码不能为空");
		}
		String code = parameters.get("code");
		if (StringUtils.isEmpty(code)) {
			throw new AuthException("验证码不能为空");
		}
		//merchant 商户web端 user 商户app端
		String key = parameters.get("key");
		ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
		HttpServletRequest request = requestAttributes.getRequest();
		//该头部属于超管端专用的属性值
		String loginType = request.getHeader("loginType");
		//平台类型 0、商户端 1、平台 2、厂家端
		//用户的平台类型 只做超管的区分处理
		Integer platformType = null;
		//超管
		if (RedisConstant.KEY_SUPER_WEB.equals(loginType)) {
			loginType = RedisConstant.WEB;
			platformType = 1;
		}
		//商户web端
		if (key.equals(RedisConstant.KEY_MERCHANT_WEB)) {
			loginType = RedisConstant.WEB;
		}
		//商户端
		if (RedisConstant.KEY_USER_APP.equals(key) ||
				RedisConstant.KEY_MERCHANT_WEB.equals(key)) {
			platformType = 0;
		}
		LoginUser userInfo = userManager.getUserInfo(username, platformType);
		if (userInfo == null) {
			throw new AuthException("您输入的账户不存在!");
		}
		if (SystemUser.STATUS_DEL == userInfo.getStatus()) {
			throw new AuthException("您输入的账号已被删除!");
		}
		if (SystemUser.STATUS_INVALID == userInfo.getStatus()) {
			throw new AuthException("您输入的账号已被禁用!");
		}
		// 校验密码
		if (!md5PasswordEncoder.matches(password, userInfo.getLoginPassword())) {
			throw new AuthException("密码错误");
		}
		String activeProfile = SpringUtils.getActiveProfile();
		//开发和测试环境不做验证
		if (!"test".equals(activeProfile) && !"dev".equals(activeProfile)) {
			//校验验证码
			validateCodeService.check(username, userInfo.getPhone(), code);
		}
		//创建token
		Map<String, Object> token = tokenService.createToken(userInfo, loginType);
		//记录登录日志
		saveLog(request, userInfo, loginType);
		//需要返回的登录信息
		Map<String, Object> resultMap = new LinkedHashMap<>();
		// token信息
		resultMap.put("access_token", token.get("access_token").toString());
		resultMap.put("token_type", "bearer");
		resultMap.put("expires_in", token.get("expires_in").toString());
		// 判断是否首次登录
		int count = userManager.getLoginLogCount(userInfo.getId());
		// yes表示首次登录，no不是
		String isFirstTimeLogin = count > 0 ? "no" : "yes";
		resultMap.put("isFirstTimeLogin", isFirstTimeLogin);
		return resultMap;
	}

	//记录登录日志
	private void saveLog(HttpServletRequest request, LoginUser userInfo, String loginType) {
		UserAgentGetter agentGetter = new UserAgentGetter(request);
		LoginRecord loginRecord = new LoginRecord();
		loginRecord.setUserId(userInfo.getId());
		loginRecord.setUserName(userInfo.getLoginName());
		loginRecord.setOsName(agentGetter.getOS());
		loginRecord.setDevice(agentGetter.getDevice());
		loginRecord.setBrowserType(agentGetter.getBrowser());
		loginRecord.setIpAddress(agentGetter.getIpAddr());
		loginRecord.setCreateTime(new Date());
		if (RedisConstant.WEB.equals(loginType)) {
			loginRecord.setLoginType(Integer.valueOf(SysConstants.WEB_LOGIN.getKey()));
		} else {
			loginRecord.setLoginType(Integer.valueOf(SysConstants.APPLET_LOGIN.getKey()));
		}
		loginRecord.setFlag(Integer.valueOf(DeleteFlag.UN_DELETE.getKey()));
		userManager.syncAddLoginLog(loginRecord);
	}

	/**
	 * @description 获取当前用户
	 * @updateTime 2021/4/3 0003 19:10
	 */
	@GetMapping("user")
	public Principal currentUser(Principal principal) {
		return principal;
	}

}
