package com.xhh.aicodehelperxhh.ai.annotation;


import java.lang.annotation.*;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface MyPointCutAnnotation {

    String value() default "";
}
