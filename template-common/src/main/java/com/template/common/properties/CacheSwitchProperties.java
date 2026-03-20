package com.template.common.properties;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/**
 * @Description 缓存开关配置
 * @Author Bing
 * @Date 2024/12/11 15:20
 */
@Component
@ConditionalOnProperty(name = "config.cache.enable", havingValue = "true", matchIfMissing = true)
public class CacheSwitchProperties {
}