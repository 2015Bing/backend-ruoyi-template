package com.template.service.user;

import com.baomidou.mybatisplus.extension.service.IService;
import com.template.domain.user.entity.UserRecord;

/**
* @author JiXuGou
* @description 针对表【c_user_record(用户记录表)】的数据库操作Service
* @createDate 2026-03-12 14:54:18
*/
public interface UserRecordService extends IService<UserRecord> {
    /**
     * 根据手机号注册用户
     * @param mobile
     * @return
     */
    Long register(String mobile);
    /**
     * 根据手机号查询用户
     * @param mobile
     * @return
     */
    UserRecord findByMobile(String mobile);
}
