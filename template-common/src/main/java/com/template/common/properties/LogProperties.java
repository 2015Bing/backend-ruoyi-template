package com.template.common.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @Description 日志配置
 * @Author Bing
 * @Date 2024/12/27 18:52
 */
@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "properties.log")
public class LogProperties {

    private Integer reqLength;

    private Integer respLength;

    private Integer origLength;
}