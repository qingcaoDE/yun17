package com.hw.auth.util;


import lombok.Data;


/**
 * 短信验证码
 */
@Data
public class SmsCodeReq {

    /**
     * 登录用户名
     */
    private String loginName;

    /**
     * 手机号码
     */
//    @NotBlank(message = "手机号码不能为空")
    private String userPhone;

    /**
     * 短信类型 1 登录 2设置支付密码
     */
    private Integer smsType;


}
