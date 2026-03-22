package com.hw.system.service.common;

import java.util.Map;

public interface SmsService {

    boolean sendValidateSms(String userPhone, String msg,
                            Integer codeType, String userType,
                            String loginName);

    boolean verificationSmsCode(String userPhone, String code,
                                Integer codeType, String userType);

    /**
     * @Description 系统端使用发送验证码
     * @Date 2023/1/12 15:14
     * @param loginName
     * @param userPhone
     * @param msg
     * @param codeType
     * @Return void
     * @Throws
     * @Author hewen
     */
    boolean sendAuthValidateSms(String loginName, String userPhone, String msg, Integer codeType);

    /**
     * @Description (发送短信)
     * @Date 2023/1/14 10:40
     * @param userPhone 手机号码
     * @param templateId 模板code字符
     * @param smsMsg 消息体 通过SmsMsgUtil.getSmsMsg 获取
     * @param userType 用户类型 1、商户 2、骑手 3、渠道
     * @param loginName 登录名称 商户为登录 骑手为手机号码
     * @Return boolean
     * @Throws
     * @Author hewen
     */
    boolean sendSms(String userPhone,
                    String templateId,
                    Map<String, Object> smsMsg,
                    Integer userType,
                    String loginName);

    /**
     * 余额不足警告
     */
    void sendMonetNotifySms(String userPhone);

}
