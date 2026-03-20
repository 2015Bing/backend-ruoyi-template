package com.template.domain.user.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 用户收货地址表
 * @TableName c_user_address
 */
@TableName(value ="c_user_address")
@Data
public class UserAddress implements Serializable {
    /**
     * 主键id
     */
    @TableId(type = IdType.AUTO)
    private Long addressId;

    /**
     * 收货人姓名
     */
    private String name;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 所在省份id
     */
    private Integer provinceId;

    /**
     * 所在城市id
     */
    private Integer cityId;

    /**
     * 所在区id
     */
    private Integer regionId;

    /**
     * 新市辖区(该字段用于记录region表中没有的市辖区)
     */
    private String district;

    /**
     * 详细地址
     */
    private String detail;

    /**
     * 用户id
     */
    private Long userId;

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