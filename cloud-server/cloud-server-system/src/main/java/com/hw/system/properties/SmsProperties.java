package com.hw.system.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "sms.config")
public class SmsProperties {

    private String appId;

    private String appKey;

    private String timestampUrl;

    private String serverUrl;

    private String templateServerUrl;

}
