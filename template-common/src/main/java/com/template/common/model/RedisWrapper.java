package com.template.common.model;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * @Description
 * @Author Bing
 * @Date 2024/11/1 16:40
 */
@Getter
@Setter
public class RedisWrapper<T> implements Serializable {

    public T data;

    public RedisWrapper(T data){
        this.data = data;
    }
}