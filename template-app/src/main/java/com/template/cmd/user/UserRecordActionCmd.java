package com.template.cmd.user;

import cn.hutool.core.util.ObjectUtil;
import com.template.common.iface.IUserAuthService;
import com.template.domain.user.entity.UserRecord;
import com.template.service.user.UserRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
@RequiredArgsConstructor
@Component
public class UserRecordActionCmd {

    private final UserRecordService userRecordService;

    private final IUserAuthService userAuthService;

    /**
     * 登录(第一次登录会进行注册再登录)
     * @param mobile 手机号
     * @param code 验证码
     */
    public String login(String mobile,String code){
        // 查询用户是否存在
        UserRecord userRecord = userRecordService.findByMobile(mobile);
        if(ObjectUtil.isNotNull(userRecord)){
            // 用户存在直接登录
            return userAuthService.auth(null,userRecord.getId());
        }
        // 注册用户
        Long userId = userRecordService.register(mobile);
        return userAuthService.auth(null,userId);
    }
}
