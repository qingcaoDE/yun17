package com.hw.system.api.factory;

import com.hw.system.api.RemoteSmsService;
import org.springframework.cloud.openfeign.FallbackFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@Component
public class RemoteSmsFallbackFactory implements FallbackFactory<RemoteSmsService> {

    @Override
    public RemoteSmsService create(Throwable throwable) {
        throwable.printStackTrace();
        log.error("系统服务调用失败:{}", throwable.getMessage());
        return new RemoteSmsService() {
            @Override
            public boolean sendSms(String userPhone, String templateId, Map<String, Object> smsMsg,
                                   Integer userType, String loginName) {
                return false;
            }

            @Override
            public boolean sendValidateSms(String userPhone, String msg, Integer codeType, String userType, String loginName) {
                return false;
            }

            @Override
            public boolean sendAuthValidateSms(String loginName, String userPhone, String msg, Integer codeType) {
                return false;
            }

            @Override
            public boolean verificationSmsCode(String userPhone, String code, Integer codeType, String userType) {
                return false;
            }

        };
    }

}
