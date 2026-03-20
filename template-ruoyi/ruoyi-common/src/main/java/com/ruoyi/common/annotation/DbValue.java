package com.ruoyi.common.annotation;

import java.lang.annotation.*;

/**
 * @Description DbValue
 * @Author Bing
 * @Date 2025/8/5 11:15
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface DbValue {
    String value();
}