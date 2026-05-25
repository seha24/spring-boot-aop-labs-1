package com.seha.aop.aspect;


import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    //related advices for logging
    //@Before("execution(public void addAccount())")
    @Before("execution(public void com.seha.aop.dao.AccountDAO.addAccount())")
    //@Before("execution(public void com.seha.aop.dao.AccountDAOImpl void addAccount())")
    public void beforeAddAccountAdvice(){
        System.out.println("\n::::::::::: executing @Before advice on addAccount() :::::::::::::");
    }



}
