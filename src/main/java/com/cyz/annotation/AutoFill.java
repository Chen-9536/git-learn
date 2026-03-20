package com.cyz.annotation;


import com.cyz.pojo.OperationType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 自定义注解，用于标识需要自动填充的字段
 */
@Target(ElementType.METHOD)//作用在方法上
@Retention(RetentionPolicy.RUNTIME)//运行时注解
public @interface AutoFill {
    //数据库操作类型： UPDATE,INSERT
    OperationType value();
}
