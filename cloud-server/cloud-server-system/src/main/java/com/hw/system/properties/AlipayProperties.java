package com.hw.system.properties;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@ConfigurationProperties(prefix = "alipay.miniapp.appconfig")
@Component
public class AlipayProperties {

    private String privatekey;

    private String publickey;

    private String appid;

    private String gateway;

    private String signType;

    private String aes;

    private String inputCharset;

}
