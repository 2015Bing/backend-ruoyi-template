package com.template.common.enums.base;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SmsTypeEnum {
    // 登录
    LOGIN(Byte.valueOf("0")),
    // 绑定手机号
    BIND_PHONE(Byte.valueOf("10")),
    // 注销
    LOG_OFF(Byte.valueOf("20")),
    // H5注册
    H5_REGISTER(Byte.valueOf("30"));

    private Byte type;
}
