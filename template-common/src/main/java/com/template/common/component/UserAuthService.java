package com.template.common.component;

import cn.hutool.core.util.StrUtil;
import com.template.common.constant.CacheKey;
import com.template.common.constant.CommonConstant;
import com.template.common.enums.BaseErrorCodeEnum;
import com.template.common.iface.IUserAuthService;
import com.template.common.redis.IRedisService;
import com.template.common.util.AssertBusUtils;
import com.template.common.util.TokenUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @Description 用户授权服务
 * @Author Bing
 * @Date 2024/10/22 19:12
 */
@Slf4j
@Service
public class UserAuthService implements IUserAuthService {

    @Autowired
    private IRedisService redisService;

    @Override
    public String auth(String token, Long userId) {
        if(StrUtil.isBlank(token)){
            token = TokenUtil.createToken(userId.toString());
        }
        // 删除旧token
        logout(userId);
        // 生成新token
        redisService.setValue(String.format(CacheKey.TOKEN_KEY, token), userId, CommonConstant.LOGIN_EFFECTIVETIME);
        // 缓存用户用户ID对应token
        redisService.setValue(String.format(CacheKey.USER_TOKEN, userId), token, CommonConstant.LOGIN_EFFECTIVETIME+3);
        return token;
    }

    @Override
    public Long isLogin(String token,boolean forceCheck) {
        Long userId = redisService.getValue(String.format(CacheKey.TOKEN_KEY, token),Long.class);
        if(forceCheck){
            AssertBusUtils.notNull(userId, BaseErrorCodeEnum.UNAUTHORIZED);
        }
        return userId;
    }

    @Override
    public void logout(String token) {
        redisService.delKey(String.format(CacheKey.TOKEN_KEY, token));
    }

    @Override
    public void logout(Long userId) {
        // 删除旧token
        String userTokenKey = String.format(CacheKey.USER_TOKEN, userId);
        String oldToken = redisService.getValue(userTokenKey, String.class);
        if(StrUtil.isNotBlank(oldToken)){
            logout(oldToken);
        }
    }

    @Override
    public void defer(Long userId,String token,Long deferSecond) {
        String key = String.format(CacheKey.TOKEN_KEY, token);
        Long expireSeconds = getDeferExpireTime(key, deferSecond);
        redisService.expire(key, expireSeconds.intValue());
        // user token也要做延期
        String userTokenKey = String.format(CacheKey.USER_TOKEN, userId);
        redisService.expire(userTokenKey, expireSeconds.intValue()+3);
    }

    /**
     * 返回延期时间
     * @param key
     * @param deferSecond
     * @return
     */
    private Long getDeferExpireTime(String key,Long deferSecond) {
        Long expireSeconds = redisService.getKeyExpire(key) + deferSecond+CommonConstant.NUM_THREE;
        return expireSeconds;
    }
}