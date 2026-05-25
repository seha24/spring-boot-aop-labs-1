package com.seha.aop.aspect;


import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(3)
//@Order(-1)
public class ApiAnalyticsAspect {

    @Before("com.seha.aop.aspect.AopExpressions.forDAOPackageNoGettersSetters()")
    public void performAnalytics(){
        System.out.println("\n::::::::::: executing analytics... :::::::::::::");
    }

}
