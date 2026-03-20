package com.template.common.annotation;

import java.lang.annotation.*;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface DLog {

    boolean before() default true;

    boolean after() default true;

}
