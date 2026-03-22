package com.hw.supere.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "oss.config")
public class OssProperties {

    private String endpoint;

    private String accesskey;

    private String secret;

    private String bucket;

    private String rolearn;

    private String ossEndpoint;

    private String accessUrl;
}
