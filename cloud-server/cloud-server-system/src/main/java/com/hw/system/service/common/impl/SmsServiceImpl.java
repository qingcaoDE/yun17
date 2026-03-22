package com.hw.system.service.common.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.hw.common.core.constants.RedisConstant;
import com.hw.common.core.constants.SmsCodeTypeConstants;
import com.hw.common.core.entity.common.Sms;
import com.hw.common.core.utils.sms.SmsMsgUtil;
import com.hw.common.core.utils.sms.SmsRequestEncoder;
import com.hw.common.redis.service.RedisService;
import com.hw.system.properties.SmsProperties;
import com.hw.system.service.common.ISmsEntityService;
import com.hw.system.service.common.SmsService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

@Service
@Slf4j
public class SmsServiceImpl implements SmsService {

    public static final String SIGN_VERSION = "2";

    public static final long LOGIN_SMS_TIME_OUT = 60 * 5;

    @Autowired
    private RedisService redisService;

    @Autowired
    private SmsProperties smsProperties;

    @Autowired
    private ISmsEntityService smsEntityService;

    /**
     * @Description (获取用户类型数值)
     * @Date 2023/1/12 15:43
     * @param userType
     * @Return int
     * @Throws
     * @Author hewen
     */
    private int getUserType(String userType) {
	    switch (userType) {
		    case SmsCodeTypeConstants.SYSTEM_USER -> {
			    return SmsCodeTypeConstants.SYSTEM_USER_TYPE;
		    }
		    case SmsCodeTypeConstants.T_USER -> {
			    return SmsCodeTypeConstants.T_USER_TYPE;
		    }
		    case SmsCodeTypeConstants.T_CHANNEL -> {
			    return SmsCodeTypeConstants.T_CHANNEL_TYPE;
		    }
		    default -> {
			    return 0;
		    }
	    }
    }

    @Override
    public boolean sendValidateSms(String userPhone, String msg, Integer codeType, String userType, String loginName) {
        String key = "c_sms_" + userType + "_" + userPhone + "_" + codeType;
        if (redisService.get(key) == null) {
            Map<String, Object> parameter = new HashMap<>();
            parameter.put("code", msg);
            if (sendTemplateSms(userPhone, parameter, codeType, SmsCodeTypeConstants.SHORT_MESSAGE, getUserType(userType), loginName)) {
                redisService.set(key, msg, LOGIN_SMS_TIME_OUT);
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean verificationSmsCode(String userPhone, String code, Integer codeType, String userType) {
        String key = "c_sms_" + userType + "_" + userPhone + "_" + codeType;
        String smsCode = (String) redisService.get(key);
        if (StringUtils.equals(code, smsCode)) {
            redisService.del(key);
            return true;
        }
        return false;
    }

    @Override
    public boolean sendAuthValidateSms(String loginName, String userPhone, String msg, Integer codeType) {
        String key = RedisConstant.getCodeSuffix(loginName, userPhone);
        Map<String, Object> parameter = new HashMap<>();
        parameter.put("code", msg);
        if (sendTemplateSms(userPhone, parameter, codeType, SmsCodeTypeConstants.SHORT_MESSAGE, SmsCodeTypeConstants.SYSTEM_USER_TYPE, loginName)) {
            Boolean set = redisService.set(RedisConstant.CODE_PREFIX + key, msg, LOGIN_SMS_TIME_OUT);
            if (set) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    @Override
    public boolean sendSms(String userPhone, String templateId, Map<String, Object> smsMsg, Integer userType, String loginName) {
        return sendTemplateSms(userPhone, smsMsg, SmsMsgUtil.getMsgType(templateId), templateId, userType, loginName);
    }

    private boolean sendTemplateSms(String userPhone, Map<String, Object> smsMsg,
                                    Integer msgType, String templateId,
                                   Integer userType, String loginName) {
        Sms sms = new Sms();
        sms.setContent(JSON.toJSONString(smsMsg));
        sms.setPhone(userPhone);
        sms.setMsgType(msgType);
        sms.setCreateTime(new Date());
        sms.setUserType(userType);
        sms.setLoginName(loginName);
        log.info("sms  " + templateId + "    pre  " + JSON.toJSONString(smsMsg));
        JSONObject sent;
        sent = sendTemplateSms(userPhone, smsMsg, templateId);
        log.info("sms  " + JSON.toJSONString(sent));
        if (sent != null) {
            sms.setSendId(sent.getString("sendId"));
            sms.setStatus(sent.getString("status"));
            smsEntityService.save(sms);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void sendMonetNotifySms(String userPhone) {
        Map<String, Object> parameter = new HashMap<>();
        sendTemplateSms(userPhone, parameter, Sms.MSG_TYPE_OTHER, SmsCodeTypeConstants.MONET_NOTIFY, SmsCodeTypeConstants.SYSTEM_USER_TYPE, userPhone);
    }

    public JSONObject sendTemplateSms(String phone, Map<String, Object> smsMsg, String project) {
        TreeMap<String, String> requestData = new TreeMap<>();
        requestData.put("appid", smsProperties.getAppId());
        requestData.put("to", phone);
        requestData.put("project", project);
        String timestamp = getTimestamp();
        requestData.put("timestamp", timestamp);
        requestData.put("sign_type", "md5");
        requestData.put("sign_version", SIGN_VERSION);
        String signStr =
                smsProperties.getAppId() + smsProperties.getAppKey() +
                        SmsRequestEncoder.formatRequest(requestData) +
                        smsProperties.getAppId() + smsProperties.getAppKey();
        log.info("signStr  " + signStr);
        requestData.put("signature", SmsRequestEncoder.encode("md5", signStr));
        requestData.put("vars", JSON.toJSONString(smsMsg));
        log.info("send  url " + smsProperties.getTimestampUrl());
        HttpPost httpPost = new HttpPost(smsProperties.getTemplateServerUrl());
        httpPost.setHeader("Accept", "application/json");
        httpPost.setHeader("Content-Type", "application/json");
        StringEntity entity = new StringEntity(JSONObject.toJSONString(requestData), "UTF-8");
        httpPost.setEntity(entity);
        try {
            CloseableHttpClient closeableHttpClient = HttpClientBuilder.create().build();
            HttpResponse response = closeableHttpClient.execute(httpPost);
            HttpEntity httpEntity = response.getEntity();
            if (httpEntity != null) {
                String jsonStr = EntityUtils.toString(httpEntity, "UTF-8");
                log.info(" sms res  " + jsonStr);
                if (StringUtils.isNotBlank(jsonStr)) {
                    return JSONObject.parseObject(jsonStr);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            log.error(" sendSms  ", e);
        }
        return null;
    }

    //获取时间戳
    private String getTimestamp() {
        CloseableHttpClient closeableHttpClient = HttpClientBuilder.create().build();
        HttpGet httpget = new HttpGet(smsProperties.getTimestampUrl());
        try {
            HttpResponse response = closeableHttpClient.execute(httpget);
            HttpEntity httpEntity = response.getEntity();
            String jsonStr = EntityUtils.toString(httpEntity, "UTF-8");
            if (jsonStr != null) {
                JSONObject json = JSONObject.parseObject(jsonStr);
                return json.getString("timestamp");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

}
