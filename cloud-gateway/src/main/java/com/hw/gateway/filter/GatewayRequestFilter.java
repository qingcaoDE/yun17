package com.hw.gateway.filter;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.hw.common.core.constants.RedisConstant;
import com.hw.common.core.utils.bean.ServletUtils;
import com.hw.common.core.utils.bean.StringUtils;
import com.hw.common.core.vo.system.LoginUser;
import com.hw.common.core.web.entity.AjaxResult;
import com.hw.common.core.web.entity.Response;
import com.hw.common.redis.service.RedisService;
import com.hw.common.security.service.TokenService;
import com.hw.gateway.configure.IgnoreWhiteProperties;
import com.hw.gateway.properties.CloudGatewayProperties;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ArrayUtils;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.route.Route;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;

import static org.springframework.cloud.gateway.support.ServerWebExchangeUtils.*;

/**
 * @ProjectName GatewayRequestFilter
 * @author Administrator
 * @version 1.0.0
 * @Description
 * @createTime 2021/4/3 0003 19:56
 */
@Slf4j
@Component
public class GatewayRequestFilter implements GlobalFilter, Ordered {

	@Resource
	private IgnoreWhiteProperties ignoreWhite;

	@Resource
	private CloudGatewayProperties cloudGatewayProperties;

	@Resource
	private RedisService redisService;

	@Resource
	private TokenService tokenService;

	private AntPathMatcher pathMatcher = new AntPathMatcher();

	/**
	 * @Description 过滤器 可以设置头部信息传递
	 * @Date 2023/11/22 15:37
	 * @param exchange
	 * @param chain
	 * @Return reactor.core.publisher.Mono<java.lang.Void>
	 * @Throws
	 * @Author hewen
	 */
	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		ServerHttpRequest request = exchange.getRequest();
		ServerHttpResponse response = exchange.getResponse();
		String url = exchange.getRequest().getURI().getPath();
		//跳过不需要验证的路径
		if (StringUtils.matches(url, ignoreWhite.getWhites())) {
			printLog(exchange);
			return chain.filter(exchange);
		}
		// 禁止客户端的访问资源逻辑
		Mono<Void> checkForbidUriResult = checkForbidUri(request, response);
		if (checkForbidUriResult != null) {
			return checkForbidUriResult;
		}
		String token = getToken(exchange.getRequest());
		if (StringUtils.isBlank(token)) {
			return setUnauthorizedResponse(exchange, "认证已失效", HttpStatus.UNAUTHORIZED.value());
		}
		String tokenKey = tokenService.getTokenKey(token);
		LoginUser loginUser = redisService.getCacheObject(tokenKey);
		if (loginUser == null) {
			return setUnauthorizedResponse(exchange, "登录状态已过期", HttpStatus.UNAUTHORIZED.value());
		}
		//保留一个后端无限使用的token
		if (!token.equals("001")) {
			Long expire = redisService.getExpire(tokenKey);
			//过期时间小于24小时
			if (expire < RedisConstant.THRESHOLD) {
				// 续命过期时间
				redisService.expire(tokenKey, RedisConstant.EXPIRE_TIME);
				redisService.expire(tokenService.getUserKey(Long.valueOf(loginUser.getId()), token), RedisConstant.EXPIRE_TIME);
			}
		}
		//赋值需要数据 该数据在个服务之前传输 主要方便判断用户的属性
		ServerHttpRequest mutableReq = exchange.getRequest().mutate()
				.header(RedisConstant.DETAILS_USER_ID, loginUser.getId())
				.header(RedisConstant.DETAILS_USERNAME, ServletUtils.urlEncode(loginUser.getLoginName()))
				.header(RedisConstant.DETAILS_PLATFORM_TYPE, loginUser.getPlatformType().toString())
				.header(RedisConstant.DETAILS_TYPE, loginUser.getType().toString())
				.header(RedisConstant.DETAILS_MERCHANTS_ID, loginUser.getMerchantsId())
				.build();
		ServerWebExchange newExchange = exchange.mutate().request(mutableReq).build();
		printLog(exchange);
		return chain.filter(newExchange);
	}

	/**
	 * 获取请求token
	 */
	private String getToken(ServerHttpRequest request) {
		String token = request.getHeaders().getFirst(RedisConstant.HEADER);
		if (token == null) {
			return null;
		}
		if (StringUtils.isNotEmpty(token) && token.startsWith(RedisConstant.TOKEN_PREFIX)) {
			token = token.replace(RedisConstant.TOKEN_PREFIX, "");
		}
		return token;
	}

	private Mono<Void> setUnauthorizedResponse(ServerWebExchange exchange, String msg, int code) {
		ServerHttpResponse response = exchange.getResponse();
		response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
		response.setStatusCode(HttpStatus.OK);
		log.error("[鉴权异常处理]请求路径:{},[异常消息为:]{}", exchange.getRequest().getPath(), msg);
		return response.writeWith(Mono.fromSupplier(() -> {
			DataBufferFactory bufferFactory = response.bufferFactory();
			if (code == HttpStatus.UNAUTHORIZED.value()) {
				return bufferFactory.wrap(JSON.toJSONBytes(AjaxResult.error(code, msg)));
			}
			return bufferFactory.wrap(JSON.toJSONBytes(AjaxResult.error(msg)));
		}));
	}

	/**
	 * @title: 禁止客户端的访问资源逻辑
	 * @description: 禁止客户端的访问资源逻辑
	 * @author: Administrator
	 * @date: 2021/2/26 0026 14:35
	 */
	private Mono<Void> checkForbidUri(ServerHttpRequest request, ServerHttpResponse response) {
		String uri = request.getPath().toString();
		boolean shouldForward = true;
		String forbidRequestUri = cloudGatewayProperties.getForbidRequestUri();
		String[] forbidRequestUris = StringUtils.splitByWholeSeparatorPreserveAllTokens(forbidRequestUri, ",");
		if (forbidRequestUris != null && ArrayUtils.isNotEmpty(forbidRequestUris)) {
			for (String u : forbidRequestUris) {
				if (pathMatcher.match(u, uri)) {
					shouldForward = false;
				}
			}
		}
		if (!shouldForward) {
			Response myResponse = new Response().failMessage("该URI不允许外部访问");
			return makeResponse(response, myResponse);
		}
		return null;
	}

	private Mono<Void> makeResponse(ServerHttpResponse response, Response myResponse) {
		response.setStatusCode(HttpStatus.FORBIDDEN);
		response.getHeaders().add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);
		DataBuffer dataBuffer = response.bufferFactory().wrap(JSONObject.toJSONString(myResponse).getBytes());
		return response.writeWith(Mono.just(dataBuffer));
	}

	/**
	 * @title: 打印转发日志
	 * @description: 打印转发日志
	 * @author: Administrator
	 * @date: 2021/2/26 0026 14:36
	 */
	private void printLog(ServerWebExchange exchange) {
		URI url = exchange.getAttribute(GATEWAY_REQUEST_URL_ATTR);
		Route route = exchange.getAttribute(GATEWAY_ROUTE_ATTR);
		LinkedHashSet<URI> uris = exchange.getAttribute(GATEWAY_ORIGINAL_REQUEST_URL_ATTR);
		URI originUri = null;
		if (uris != null) {
			originUri = uris.stream().findFirst().orElse(null);
		}
		if (url != null && route != null && originUri != null) {
			log.info("转发请求：{}://{}{} --> 目标服务：{}，目标地址：{}://{}{}，转发时间：{}",
					originUri.getScheme(), originUri.getAuthority(), originUri.getPath(),
					route.getId(), url.getScheme(), url.getAuthority(), url.getPath(), LocalDateTime.now()
			);
		}
	}

	@Override
	public int getOrder() {
		return HIGHEST_PRECEDENCE;
	}

}