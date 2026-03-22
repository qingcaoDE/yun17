package com.hw.system.api;


import com.hw.common.core.constants.ServerConstant;
import com.hw.system.api.factory.RemoteSmsFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

/**
 * @Description (短信远程服务)
 * @PackageName com.jiulai.system.api
 * @Classname RemoteSmsService
 * @Author hewen
 * @Date 2023/1/12 10:16
 */
@Service
@FeignClient(contextId = "remoteSmsService", value = ServerConstant.HW_SERVER_SYSTEM, fallbackFactory = RemoteSmsFallbackFactory.class)
public interface RemoteSmsService {

    /**
     * @Description 发送短信
     * @Date 2023/7/4 17:21
     * @param userPhone 用户手机号
     * @param templateId 模板名称 SmsCodeTypeConstants中的模板类型
     * @param smsMsg 发送的消息体 SmsMsgUtil.getSmsMsg可以集中获取
     * @param userType 用户类型 SmsCodeTypeConstants中的用户类型
     * @param loginName 用户的名称 可根据自己的不同端 放入需要的值
     * @Return boolean 返回是否发送消息成功
     * @Throws
     * @Author hewen
     */
    @PostMapping("/system/sms/send")
    boolean sendSms(
            @RequestParam("userPhone") String userPhone,
            @RequestParam("templateId") String templateId,
            @SpringQueryMap Map<String, Object> smsMsg,
            @RequestParam("userType") Integer userType,
            @RequestParam("loginName") String loginName);

    /**
     * @Description 发送验证码
     * @Date 2023/1/12 10:07
     * @param userPhone 用户手机号
     * @param msg 验证码code
     * @param codeType 用户类型表字段
     * @param userType 用户类型 SmsCodeTypeConstants中的用户类型
     * @param loginName 用户的名称 可根据自己的不同端 放入需要的值
     * @Return boolean
     * @Throws
     * @Author hewen
     */
    @PostMapping("/system/sms/sendValidateSms")
    boolean sendValidateSms(@RequestParam("userPhone") String userPhone,
                            @RequestParam("msg") String msg,
                            @RequestParam("codeType") Integer codeType,
                            @RequestParam("userType") String userType,
                            @RequestParam("loginName") String loginName);

    /**
     * @Description 系统端使用发送验证码
     * @Date 2023/1/12 14:37
     * @param loginName
     * @param userPhone
     * @param msg
     * @param codeType
     * @Return boolean
     * @Throws
     * @Author hewen
     */
    @PostMapping("/system/sms/sendAuthValidateSms")
    boolean sendAuthValidateSms(@RequestParam("loginName") String loginName,
                                @RequestParam("userPhone") String userPhone,
                                @RequestParam("msg") String msg,
                                @RequestParam("codeType") Integer codeType);

    /**
     * @Description (验证验证码)
     * @Date 2023/1/12 16:14
     * @Return boolean
     * @Throws
     * @Author hewen
     */
    @PostMapping("/system/sms/verificationSmsCode")
    boolean verificationSmsCode(@RequestParam("userPhone") String userPhone, @RequestParam("code") String code,
                                @RequestParam("codeType") Integer codeType, @RequestParam("userType") String userType);

}




