package com.template.model.user.resp;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
public class FrontUserAddressSimpleVO implements Serializable {

    /**
     * 地址ID
     */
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
}
