package com.template.domain.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.template.domain.user.entity.UserCart;
import org.springframework.stereotype.Repository;

/**
* @author JiXuGou
* @description 针对表【c_user_cart(用户购物车)】的数据库操作Mapper
* @createDate 2026-03-12 14:54:12
* @Entity com.store.domain.UserCart
*/
@Repository
public interface UserCartMapper extends BaseMapper<UserCart> {

}




