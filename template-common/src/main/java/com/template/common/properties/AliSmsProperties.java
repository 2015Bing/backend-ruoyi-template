package com.template.common.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @Description AliSms
 * @Author Bing
 * @Date 2025/4/10 10:10
 */
@Data
@Component
@ConfigurationProperties(prefix = "ali.sms")
public class AliSmsProperties {

    private String accessKeyId;

    private String accessKeySecret;

    private String sign;

    private String templateCode;
}