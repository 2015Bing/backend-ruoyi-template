package com.template.common.enums.base;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ImgCarouselTypeEnum {

    HOME(Byte.valueOf("0"))
    ;

    private Byte type;

}
