package com.template.domain.user.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 用户购物车
 * @TableName c_user_cart
 */
@TableName(value ="c_user_cart")
@Data
public class UserCart implements Serializable {
    /**
     * ID
     */
    @TableId(type = IdType.AUTO)
    private Long cartId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 商品
     */
    private Long productId;

    /**
     * 商品SKUID
     */
    private Long productSkuId;

    /**
     * 商品数量
     */
    private Integer totalNum;

    /**
     * 加入时价格
     */
    private BigDecimal joinPrice;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}