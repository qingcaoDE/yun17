package com.hw.common.security.feign;

import com.hw.common.core.constants.RedisConstant;
import com.hw.common.core.utils.bean.ServletUtils;
import com.hw.common.core.utils.bean.StringUtils;
import com.hw.common.core.utils.http.IpUtils;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @Description (feign 请求拦截器)
 * @PackageName com.hw.common.security.feign
 * @Classname FeignRequestInterceptor
 * @Author hewen
 * @Date 2022/12/10 10:45
 */
@Component
@Slf4j
public class FeignRequestInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate requestTemplate) {
        HttpServletRequest httpServletRequest = ServletUtils.getRequest();
        if (httpServletRequest != null) {
            Map<String, String> headers = getHeaders(httpServletRequest);
//            // 传递用户信息请求头
            extracted(headers, requestTemplate, RedisConstant.DETAILS_USER_ID);
            extracted(headers, requestTemplate, RedisConstant.DETAILS_USERNAME);
            extracted(headers, requestTemplate, RedisConstant.DETAILS_PLATFORM_TYPE);
            extracted(headers, requestTemplate, RedisConstant.DETAILS_TYPE);
            extracted(headers, requestTemplate, RedisConstant.DETAILS_MERCHANTS_ID);
            extracted(headers, requestTemplate, RedisConstant.AUTHORIZATION_HEADER);
            //传递所有信息
            //feign源码问题，带"content-length" 会报错
//            headers.remove("content-length");
//            https://github.com/spring-cloud/spring-cloud-openfeign/issues/390
//            remove the header param content-length can resolve it
//            for (String headerName : headers.keySet()) {
//                requestTemplate.header(headerName, headers.get(headerName));
//            }
            // 配置客户端IP
            requestTemplate.header("X-Forwarded-For", IpUtils.getIpAddr(ServletUtils.getRequest()));
        }
    }

    private static void extracted(Map<String, String> headers, RequestTemplate requestTemplate, String key) {
        String value = headers.get(key);
        if (StringUtils.isNotEmpty(value)) {
            requestTemplate.header(key, value);
        }
    }

    //拿到请求头信息
    public static Map<String, String> getHeaders(HttpServletRequest request) {
        Map<String, String> map = new LinkedHashMap<>();
        Enumeration<String> enumeration = request.getHeaderNames();
        if (enumeration != null) {
            while (enumeration.hasMoreElements()) {
                String key = enumeration.nextElement();
                String value = request.getHeader(key);
                map.put(key, value);
            }
        }
        return map;
    }

}
