package com.template.model.user.resp;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
public class FrontUserCartSimpleVO implements Serializable {

    /**
     * 产品id
     */
    private Long productId;

    /**
     * 产品名称
     */
    private String productName;

    /**
     * 划线价
     */
    private BigDecimal linePrice;

    /**
     * 封面图
     */
    private String coverUrl;

    /**
     * 实际销量
     */
    private Long salesActual;

    /**
     * 产品SKU id
     */
    private Long productSkuId;

    /**
     * 产品SKU图片
     */
    private String productSkuImageUrl;

    /**
     * 产品SKU价格
     */
    private BigDecimal productSkuPrice;

    /**
     * 产品SKU划线价
     */
    private BigDecimal productSkuLinePrice;
}
