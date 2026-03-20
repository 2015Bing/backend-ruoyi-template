package com.template.service.user.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.template.common.constant.CommonConstant;
import com.template.domain.user.entity.UserRecord;
import com.template.domain.user.mapper.UserRecordMapper;
import com.template.service.user.UserRecordService;
import org.springframework.stereotype.Service;

/**
* @author JiXuGou
* @description 针对表【c_user_record(用户记录表)】的数据库操作Service实现
* @createDate 2026-03-12 14:54:18
*/
@Service
public class UserRecordServiceImpl extends ServiceImpl<UserRecordMapper, UserRecord>
    implements UserRecordService {

    @Override
    public Long register(String mobile) {
        UserRecord userRecord = new UserRecord();
        userRecord.setMobile(mobile);
        this.save(userRecord);
        return userRecord.getId();
    }

    @Override
    public UserRecord findByMobile(String mobile) {
        LambdaQueryWrapper<UserRecord> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UserRecord::getMobile,mobile);
        queryWrapper.eq(UserRecord::getIsDelete, CommonConstant.NOT_DELETE);
        queryWrapper.last("limit 1");
        return this.getOne(queryWrapper);
    }
}




