package com.template.common.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @Description 阿里云OSS配置
 * @Author Bing
 * @Date 2024/11/5 19:33
 */
@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "properties.aliyun.oss")
public class AliyunOssProperties {

    private String bucket;

    private String accessKeyId;

    private String accessKeySecret;

    private String domain;

    private String endpoint;

    private String downloadUrl;

}