package com.hw.system.controller.system;

import com.hw.system.service.common.SmsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.Map;

/**
 * @Description (短信发送控制层)
 * @PackageName com.hw.thirdservice.controller
 * @Classname SmsController
 * @Author hewen
 * @Date 2023/1/11 16:05
 */
@RestController
@RequestMapping("/sms")
public class SmsController {

    @Resource
    private SmsService smsService;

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
    @PostMapping("/send")
    public boolean sendSms(@RequestParam("userPhone") String userPhone,
                           @RequestParam("templateId") String templateId,
                           @RequestParam Map<String, Object> smsMsg,
                           @RequestParam("userType") Integer userType,
                           @RequestParam("loginName") String loginName) {
        return smsService.sendSms(userPhone, templateId, smsMsg, userType, loginName);
    }

    /**
     * @Description (发送验证码)
     * @Date 2023/1/12 10:07
     * @param userPhone
     * @param msg
     * @param codeType
     * @Return boolean
     * @Throws
     * @Author hewen
     */
    @PostMapping("/sendValidateSms")
    boolean
    sendValidateSms(@RequestParam("userPhone") String userPhone,
                            @RequestParam("msg") String msg,
                            @RequestParam("codeType") Integer codeType,
                            @RequestParam("userType") String userType,
                            @RequestParam("loginName") String loginName) {
        return smsService.sendValidateSms(userPhone, msg, codeType, userType, loginName);
    }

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
    @PostMapping("/sendAuthValidateSms")
    boolean sendAuthValidateSms(@RequestParam("loginName") String loginName,
                                @RequestParam("userPhone") String userPhone,
                                @RequestParam("msg") String msg,
                                @RequestParam("codeType") Integer codeType) {
        return smsService.sendAuthValidateSms(loginName, userPhone, msg, codeType);
    }

    /**
     * @Description (验证验证码)
     * @Date 2023/1/12 16:14
     * @Return boolean
     * @Throws
     * @Author hewen
     */
    @PostMapping("/verificationSmsCode")
    boolean verificationSmsCode(@RequestParam("userPhone") String userPhone,
                                @RequestParam("code") String code,
                                @RequestParam("codeType") Integer codeType,
                                @RequestParam("userType") String userType) {
        return smsService.verificationSmsCode(userPhone, code, codeType, userType);
    }

}
