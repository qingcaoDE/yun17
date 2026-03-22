package com.hw.auth.service;

import com.hw.auth.properties.ValidateCodeProperties;
import com.hw.common.core.constants.RedisConstant;
import com.hw.common.core.exception.AuthException;
import com.hw.common.redis.service.RedisService;
import com.wf.captcha.GifCaptcha;
import com.wf.captcha.SpecCaptcha;
import com.wf.captcha.base.Captcha;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * @Description (验证代码服务)
 * @createTime 2021/4/3 0003 19:13
 */
@Service
public class ValidateCodeService {

    @Autowired
    private RedisService redisService;

    /**
     * @description 生成验证码
     * @updateTime 2021/4/3 0003 19:13
     */
    public void create(HttpServletRequest request, HttpServletResponse response) throws IOException, AuthException {
        String key = request.getParameter("key");
        if (StringUtils.isBlank(key)) {
            throw new AuthException("验证码key不能为空");
        }
        ValidateCodeProperties code = new ValidateCodeProperties();
        setHeader(response, code.getType());

        Captcha captcha = createCaptcha(code);
        redisService.set(RedisConstant.CODE_PREFIX + key, StringUtils.lowerCase(captcha.text()), code.getTime());
        captcha.out(response.getOutputStream());
    }

    /**
     * 校验验证码
     */
    public void check(String username, String phone, String code) throws AuthException {
        String key = RedisConstant.getCodeSuffix(username, phone);
        Object codeInRedis = redisService.get(RedisConstant.CODE_PREFIX + key);
        if (StringUtils.isBlank(code)) {
            throw new AuthException("请输入验证码");
        }
        if (codeInRedis == null) {
            throw new AuthException("验证码不存在或已过期");
        }
        if (!StringUtils.equalsIgnoreCase(code, codeInRedis.toString())) {
            throw new AuthException("验证码不正确");
        }
        //未拦截情况下删除验证码
        redisService.deleteObject(RedisConstant.CODE_PREFIX + key);
    }

    /**
     * @description 生成验证码
     * @updateTime 2021/4/3 0003 19:14
     */
    private Captcha createCaptcha(ValidateCodeProperties code) {
        Captcha captcha;
        if (StringUtils.equalsIgnoreCase(code.getType(), RedisConstant.GIF)) {
            captcha = new GifCaptcha(code.getWidth(), code.getHeight(), code.getLength());
        } else {
            captcha = new SpecCaptcha(code.getWidth(), code.getHeight(), code.getLength());
        }
        captcha.setCharType(code.getCharType());
        return captcha;
    }

    /**
     * @description 设置头部信息
     * @updateTime 2021/4/3 0003 19:14
     */
    private void setHeader(HttpServletResponse response, String type) {
        if (StringUtils.equalsIgnoreCase(type, RedisConstant.GIF)) {
            response.setContentType(MediaType.IMAGE_GIF_VALUE);
        } else {
            response.setContentType(MediaType.IMAGE_PNG_VALUE);
        }
        response.setHeader(HttpHeaders.PRAGMA, "No-cache");
        response.setHeader(HttpHeaders.CACHE_CONTROL, "no-cache");
        response.setDateHeader(HttpHeaders.EXPIRES, 0L);
    }

}