package com.cyz.aspect;

import com.cyz.annotation.AutoFill;
import com.cyz.pojo.OperationType;
import com.cyz.utils.ThreadLocalUtils;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.util.Map;
/**
 * 自动填充切面
 */
@Component
@Aspect
@Slf4j
public class AutoFillAspect{
    //切入点
    @Pointcut("execution(* com.cyz.mapper.*.*(..)) &&@annotation(com.cyz.annotation.AutoFill)")
    public void autoFillPointCut(){}
    //定义通知 前置通知，后置通知，异常通知，最终通知，环绕通知
    @Before("autoFillPointCut()")//前置通知
    public void autoFill(JoinPoint joinPoint){
        //获取注解参数
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();//方法签名
        AutoFill autoFill = signature.getMethod().getAnnotation(AutoFill.class);//获取注解对象
        OperationType value = autoFill.value();//获取注解参数
        //获取方法参数
        Object[] args = joinPoint.getArgs();
        if(args == null || args.length == 0){
            return;
        }
        Object object = args[0];
        //准备赋值的数据
        LocalDateTime now = LocalDateTime.now();
        //统一赋值
        if (value == OperationType.INSERT){
            try {
                Method setCreateTime = object.getClass().getDeclaredMethod("setCreateTime", LocalDateTime.class);
                Method setUpdateTime = object.getClass().getDeclaredMethod("setUpdateTime", LocalDateTime.class);
                setCreateTime.invoke(object,now);
                setUpdateTime.invoke(object,now);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }else if (value == OperationType.UPDATE){
            try {
                Method setUpdateTime = object.getClass().getDeclaredMethod("setUpdateTime", LocalDateTime.class);
                setUpdateTime.invoke(object,now);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
