package com.seha.aop.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

//@Aspect
public class AopExpressions {

    //create a Pointcut for all methods in dao package execution
    @Pointcut("execution(* com.seha.aop.dao.*.*(..))")
    public void forDAOPackage(){}

    //create a Pointcut for getter only methods execution
    @Pointcut("execution(* com.seha.aop.dao.*.get*(..))")
    public void getters(){}

    //create a Pointcut for setter only methods execution
    @Pointcut("execution(* com.seha.aop.dao.*.set*(..))")
    public void setters(){}

    //create a Pointcut for including all methods in dao package with excluding getters and setters methods
    @Pointcut("forDAOPackage() && !(getters() || setters())")
    public void forDAOPackageNoGettersSetters(){}

}
