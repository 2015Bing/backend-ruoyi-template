package com.template.domain.user.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 用户记录表
 * @TableName c_user_record
 */
@TableName(value ="c_user_record")
@Data
public class UserRecord implements Serializable {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户昵称
     */
    private String nickName;

    /**
     * 用户头像
     */
    private String avatarUrl;

    /**
     * 用户手机号
     */
    private String mobile;

    /**
     * 启用0 禁用1
     */
    private Byte status;

    /**
     * 角色类型0:普通用户 10：主播
     */
    private Byte roleType;

    /**
     * 是否删除0:正常 1:删除
     */
    private Byte isDelete;

    /**
     * 注销时间
     */
    private Date logOffTime;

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