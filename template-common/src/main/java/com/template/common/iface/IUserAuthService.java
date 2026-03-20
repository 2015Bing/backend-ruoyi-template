package com.template.common.iface;

public interface IUserAuthService {
    /**
     * 登录
     * @param token
     * @param userId
     * @return
     */
    String auth(String token,Long userId);

    /**
     * 是否登录
     * @param token
     * @return
     */
    Long isLogin(String token,boolean forceCheck);
    /**
     * 退出登录
     * @param token
     */
    void logout(String token);
    /**
     * 退出登录
     * @param userId
     */
    void logout(Long userId);
    /**
     * 延期
     * @param token
     */
    void defer(Long userId,String token,Long deferSecond);
}
