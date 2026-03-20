package com.template.common.model;

import lombok.Getter;
import lombok.Setter;

/**
 * @Description BaseWrapper
 * @Author Bing
 * @Date 2026/2/2 8:55
 */
@Getter
@Setter
public class BaseWrapper<T>{

    private T data;
}