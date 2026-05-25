package com.seha.aop.aspect;


import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    //related advices for logging

    //create a Pointcut for all methods in dao package execution
    @Pointcut("execution(* com.seha.aop.dao.*.*(..))")
    private void forDAOPackage(){}

    //create a Pointcut for getter only methods execution
    @Pointcut("execution(* com.seha.aop.dao.*.get*(..))")
    private void getters(){}

    //create a Pointcut for setter only methods execution
    @Pointcut("execution(* com.seha.aop.dao.*.set*(..))")
    private void setters(){}

    //create a Pointcut for including all methods in dao package with excluding getters and setters methods
    @Pointcut("forDAOPackage() && !(getters() || setters())")
    private void forDAOPackageNoGettersSetters(){}



    @Before("forDAOPackageNoGettersSetters()")
    public void beforeAddAccountAdvice(){
        System.out.println("\n::::::::::: executing @Before advice on addAccount() :::::::::::::");
    }

    @Before("forDAOPackageNoGettersSetters()")
    public void performAnalytics(){
        System.out.println("\n::::::::::: executing analytics... :::::::::::::");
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
