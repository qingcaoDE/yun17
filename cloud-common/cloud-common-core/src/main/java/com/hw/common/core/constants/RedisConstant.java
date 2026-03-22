package com.hw.common.core.constants;

/**
 * @ProjectName MyConstant
 * @author Administrator
 * @version 1.0.0
 * @Description
 * @createTime 2021/4/3 0003 19:27
 */
public class RedisConstant {

    /**
     * 令牌自定义标识
     */
    public static final String HEADER = "Authorization";

    /**
     * 令牌前缀
     */
    public static final String TOKEN_PREFIX = "bearer ";

    /**
     * 令牌有效期（分钟） 7天
     */
    public final static long TOKEN_EXPIRE = 168 * 60;

    /**
     * 令牌有效期过期时间（秒）
     */
    public final static long EXPIRE_TIME = TOKEN_EXPIRE * 60;

    /**
     * 判断过期时间续时门槛 24小时
     */
    public final static long THRESHOLD = 24 * 60 * 60;

    //==================验证码=======================

    /**
     * gif类型
     */
    public static final String GIF = "gif";

    /**
     * png类型
     */
    public static final String PNG = "png";

    /**
     * 超管、商户验证码 key前缀
     */
    public static final String CODE_PREFIX = "captcha:";

    public static final String RATE_LIMIT_PREFIX = "rate_limit_prefix:";

    /**
     * 超管、商户验证码 key后缀
     */
    public static String getCodeSuffix(String loginName, String userPhone){
        return "loginname_" + loginName + "_userphone_" + userPhone;
    }

    /**
     * 商户web端标识
     */
    public final static String KEY_MERCHANT_WEB = "merchant";

    /**
     * 商户app端标识
     */
    public final static String KEY_USER_APP = "user";

    /**
     * 超管标识
     */
    public final static String KEY_SUPER_WEB = "super";

    /**
     * 异步线程池名称
     */
    public static final String ASYNC_POOL = "hwAsyncThreadPool";

    /**
     * 排序规则：降序
     */
    public static final String ORDER_DESC = "descending";

    /**
     * web端
     */
    public final static String WEB = "web";

    /**
     * app端
     */
    public final static String APP = "app";

    /**
     * 权限缓存前缀
     */
    public final static String LOGIN_TOKEN_KEY = "login_tokens:";

    /**
     * web token
     */
    public final static String LOGIN_TOKEN_WEB_KEY = LOGIN_TOKEN_KEY + WEB + ":";

    /**
     * app token
     */
    public final static String LOGIN_TOKEN_APP_KEY = LOGIN_TOKEN_KEY + APP + ":";

    /**
     * 用户token记录
     */
    public final static String LOGIN_USER_KEY = "login_user:";

    /**
     * 用户web token记录
     */
    public final static String LOGIN_USER_WEB_KEY = LOGIN_USER_KEY + WEB + ":";

    /**
     * 用户app token记录
     */
    public final static String LOGIN_USER_APP_KEY = LOGIN_USER_KEY + APP + ":";

    /**
     * 用户ID字段
     */
    public static final String DETAILS_USER_ID = "user_id";

    /**
     * 用户名字段
     */
    public static final String DETAILS_USERNAME = "login_name";

    /**
     * 用户平台类型 0、商户端 1、平台 2、厂家端
     */
    public static final String DETAILS_PLATFORM_TYPE = "platform_type";

    /**
     * 账号类型 0：普通员工，1：管理员 区分是主账号还是子账号
     */
    public static final String DETAILS_TYPE = "type";

    /**
     * 用户商户
     */
    public static final String DETAILS_MERCHANTS_ID = "merchants_id";

    /**
     * 授权信息字段
     */
    public static final String AUTHORIZATION_HEADER = "authorization";

}