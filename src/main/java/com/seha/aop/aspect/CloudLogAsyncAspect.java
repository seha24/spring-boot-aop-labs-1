package com.seha.aop.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
//@Order(-3)
public class CloudLogAsyncAspect {

    @Before("com.seha.aop.aspect.AopExpressions.forDAOPackageNoGettersSetters()")
    public void logToCloudAsync(){
        System.out.println("\n::::::::::: logging to cloud... :::::::::::::");
    }

}
