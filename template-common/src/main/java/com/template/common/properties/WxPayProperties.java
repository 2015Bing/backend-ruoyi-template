package com.template.common.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @Description 微信支付
 * @Author Bing
 * @Date 2025/2/25 10:13
 */
@Data
@Component
@ConfigurationProperties(prefix = "wx.pay")
public class WxPayProperties {
    private String appId;
    private String mchId;
    private String mchKey;
    private String apiV3Key;
    private String KeyContent;
    private String privateKeyPath;
    private String privateCertPath;
    private String notifyUrl;
}