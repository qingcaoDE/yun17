package com.hw.common.core.configure;

import com.alibaba.fastjson2.JSON;
import com.hw.common.core.utils.http.IpUtils;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

@Aspect
@Slf4j
@Component
public class SysAop {

    private final static Logger logger = LoggerFactory.getLogger(SysAop.class);

    @Pointcut("execution(* com.hw.*.controller..*(..))")
    public void log() {

    }

    @Around("log()")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            logger.warn("why not attributes.....");
            return null;
        }
        HttpServletRequest request = attributes.getRequest();
        String ip = IpUtils.getIpAddr(request);
//        AddressUtils.getRealAddressByIP(ip);
        logger.info("ip={}-URL={}  ", ip, request.getRequestURL().toString());
        getRequestMap(point, request);
        //执行方法
        long beginTime = System.currentTimeMillis();
        Object result = point.proceed();
        //执行时长(毫秒)
        long time = System.currentTimeMillis() - beginTime;
        if (result != null) {
//            String jsonString = JSON.toJSONString(result);
//            if (jsonString.length() > 2000) {
//                logger.info("response={}" + "返回内容过大，不展示处理");
//            } else {
                logger.info("response={}", JSON.toJSONString(result));
//            }
        }
        //类方法
        return result;
    }


    /**
     * @Description (json请求参数)
     * @Date 2023/3/13 11:07
     * @param joinPoint
     * @Return void
     * @Throws
     * @Author hewen
     */
    public static void requestParam(JoinPoint joinPoint) {
        Signature signature = joinPoint.getSignature();
        // 参数名数组
        String[] parameterNames = ((MethodSignature) signature).getParameterNames();
        // 构造参数组集合
        Map<Object, Object> map = new HashMap<>();
        Object[] args = joinPoint.getArgs();
        for (int i = 0; i < args.length; i++) {
            //request/response无法使用toJSON
            if (args[i] instanceof HttpServletRequest) {
                map.put(JSON.toJSON(parameterNames[i]), "request");
            } else if (args[i] instanceof HttpServletResponse) {
                map.put(JSON.toJSON(parameterNames[i]), "response");
            } else {
                map.put(JSON.toJSON(parameterNames[i]), JSON.toJSON(args[i]));
            }
        }
        log.info("properties json[{}]", JSON.toJSON(map));
    }

    private static void getRequestMap(ProceedingJoinPoint point, HttpServletRequest request) {
        if ("application/json".equals(request.getContentType())
                || "application/json; charset=utf-8".equalsIgnoreCase(request.getContentType())
                || "application/json;charset=utf-8".equalsIgnoreCase(request.getContentType())) {
            requestParam(point);
        }
        //json之外的处理方式
        else {
            Map<String, String[]> properties = request.getParameterMap();
            if (properties == null || properties.isEmpty()) {
                return;
            }
            Iterator<Map.Entry<String, String[]>> entries = properties.entrySet().iterator();
            Map.Entry<String, String[]> entry;
            String name = "";
            String value = "";
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("properties [");
            while (entries.hasNext()) {
                entry = entries.next();
                name = entry.getKey().trim();
                Object valueObj = entry.getValue();
                if (null == valueObj) {
                    value = "";
                } else {
                    String[] values = (String[]) valueObj;
                    for (String value1 : values) {
                        value = value1 + ",";
                    }
                    value
                            = value.substring(0, value.length() - 1).trim();
                }
                try {
                    stringBuilder.append(" ")
                            .append(name)
                            .append(" = ")
                            .append(URLDecoder.decode(value, "utf-8")).append(",");
                } catch (Exception e) {
                    logger.error("", e);
                    //e.printStackTrace();
                }
            }
            stringBuilder.append("]properties");
            logger.info(stringBuilder.toString());
        }
    }

}
