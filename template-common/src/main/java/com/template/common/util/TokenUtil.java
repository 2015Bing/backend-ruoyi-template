package com.template.common.util;

import cn.hutool.core.lang.UUID;

/**
 * @Description TokenUtil
 * @Author Bing
 * @Date 2024/10/14 17:08
 */
public class TokenUtil {
    /**
     * 生成token
     * @param busId
     * @return
     */
    public static String createToken(String busId) {
        UUID uuid = UUID.fastUUID();
        return busId+uuid.toString(true);
    }
}