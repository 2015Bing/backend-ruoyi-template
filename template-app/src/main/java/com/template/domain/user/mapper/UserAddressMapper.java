package com.template.domain.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.template.domain.user.entity.UserAddress;
import org.springframework.stereotype.Repository;

/**
* @author JiXuGou
* @description 针对表【c_user_address(用户收货地址表)】的数据库操作Mapper
* @createDate 2026-03-12 14:54:06
* @Entity com.store.domain.UserAddress
*/
@Repository
public interface UserAddressMapper extends BaseMapper<UserAddress> {

}




