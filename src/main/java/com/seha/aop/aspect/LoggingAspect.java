package com.seha.aop.aspect;


import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(2)
//@Order(-2)
public class LoggingAspect {

    @Before("com.seha.aop.aspect.AopExpressions.forDAOPackageNoGettersSetters()")
    public void beforeAddAccountAdvice(){
        System.out.println("\n::::::::::: executing @Before advice on addAccount() :::::::::::::");
    }


/*
    @Pointcut("execution(* com.seha.aop.dao.*.*(..))")
    private void forDAOPackage(){}

    @Before("forDAOPackage()")
    public void beforeAddAccountAdvice(){
        System.out.println("\n::::::::::: executing @Before advice on addAccount() :::::::::::::");
    }

    @Before("forDAOPackage()")
    public void performAnalytics(){
        System.out.println("\n::::::::::: executing analytics... :::::::::::::");
    }
*/


/*
    //related advices for logging
    //@Before("execution(public void addAccount())")
    //@Before("execution(public void com.seha.aop.dao.AccountDAO.addAccount())")
    //@Before("execution(public void com.seha.aop.dao.AccountDAOImpl.addAccount())")
    //@Before("execution(public void add*())")
    //@Before("execution(* void add*())")
    //@Before("execution(void add*())")
    //@Before("execution(* add*())")
    //@Before("execution(* add*(com.seha.aop.Account))")
    //@Before("execution(* add*(com.seha.aop.Account, ..))")
    //@Before("execution(* add*(..))")
    //@Before("execution(* com.seha..add*(..))")
    //@Before("execution(* com.seha.aop.dao.*.add*(..))")
    //@Before("execution(* com.seha.aop.dao.*.*(*))")
    @Before("execution(* com.seha.aop.dao.*.*(..))")
    public void beforeAddAccountAdvice(){
        System.out.println("\n::::::::::: executing @Before advice on addAccount() :::::::::::::");
    }

*/
}
