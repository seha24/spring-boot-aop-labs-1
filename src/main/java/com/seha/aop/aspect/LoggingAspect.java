package com.seha.aop.aspect;


import com.seha.aop.Account;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Aspect
@Component
@Order(2)
//@Order(-2)
public class LoggingAspect {


    //@Around("execution(* com.seha.aop.service.TrafficFortuneService.getFortune(..))")
    @Around("execution(* com.seha.aop.service.*.getFortune(..))")
    public Object aroundGetFortune(ProceedingJoinPoint proceedingJoinPoint) throws Throwable{

        //print out the method we are advising on
        String methodSignature1 = proceedingJoinPoint.getSignature().toShortString();
        System.out.println("(-----------------) executing @Around on method: " + methodSignature1);

        //get begin timestamp
        long begin1 = System.currentTimeMillis();

        //execute the method
        Object result1 = null;

        try {
            result1 = proceedingJoinPoint.proceed();
        }catch (RuntimeException e){
            //log the exception
            System.out.println(e.getMessage());

            //rethrow the exception
            throw e;
        }

        //get end timestamp
        long end1 = System.currentTimeMillis();

        //compute duration and display
        long duration = end1 - begin1;
        System.out.println("duration:\t" + duration / 1000.0 + "s");

        return result1;
    }


/*
    //@Around("execution(* com.seha.aop.service.TrafficFortuneService.getFortune(..))")
    @Around("execution(* com.seha.aop.service.*.getFortune(..))")
    public Object aroundGetFortune(ProceedingJoinPoint proceedingJoinPoint) throws Throwable{

        //print out the method we are advising on
        String methodSignature1 = proceedingJoinPoint.getSignature().toShortString();
        System.out.println("(-----------------) executing @Around on method: " + methodSignature1);

        //get begin timestamp
        long begin1 = System.currentTimeMillis();

        //execute the method
        Object result1 = null;

        try {
            result1 = proceedingJoinPoint.proceed();
        }catch (RuntimeException e){
            //log the exception
            System.out.println(e.getMessage());

            //custom message
            result1 = "exception is handled by the aop! - the main app will never know";
        }

        //get end timestamp
        long end1 = System.currentTimeMillis();

        //compute duration and display
        long duration = end1 - begin1;
        System.out.println("duration:\t" + duration / 1000.0 + "s");

        return result1;
    }

 */


    @After("execution(* com.seha.aop.dao.AccountDAO.findAccounts(..))")
    public void afterFinallyFindAccountsAdvice(JoinPoint joinPoint){

        //print out the method we are advising
        String methodSignature1 = joinPoint.getSignature().toShortString();
        System.out.println("(-----------------) executing @After (finally) on method: " + methodSignature1);

    }


    @AfterThrowing(
            pointcut = "execution(* com.seha.aop.dao.AccountDAO.findAccounts(..))",
            throwing = "theException"
    )
    public void afterThrowingFindAccounts(JoinPoint joinPoint, Throwable theException){

        //print out the method we are advising
        String methodSignature1 = joinPoint.getSignature().toShortString();
        System.out.println(":(:(:(:(:(:(: executing @AfterThrowing on method: " + methodSignature1);

        //log the exception
        System.out.println(":(:(:(:(:(:(: executing @AfterThrowing on method: " + theException);
    }


    // advice @AfterReturning in the findAccounts() method
    @AfterReturning(
            pointcut = "execution(* com.seha.aop.dao.AccountDAO.findAccounts(..))",
            returning = "res"
    )
    public void afterReturningFindAccounts(JoinPoint joinPoint, List<Account> res){

        //print out the method we are advising
        String methodSignature1 = joinPoint.getSignature().toShortString();
        System.out.println("~~~~~~~~>>> executing @AfterRetunrning on method: " + methodSignature1);

        //print out the return of the method we are advising
        System.out.println("~~~~~~~~>>> result is: " + res);

        //post-process the data
        // ----- convert the accounts name to uppercase

        convertAccountNamesToUppercase(res);
        System.out.println("~~~~~~~~>>> result is: " + res);

    }

    private void convertAccountNamesToUppercase(List<Account> res) {
        for (var account : res){
            String upperCaseName1 = account.getName().toUpperCase();
            account.setName(upperCaseName1);
        }

    }


    @Before("com.seha.aop.aspect.AopExpressions.forDAOPackageNoGettersSetters()")
    public void beforeAddAccountAdvice(JoinPoint joinPointMethodMetaData){
        System.out.println("\n::::::::::: executing @Before advice on addAccount() :::::::::::::");


        //display the method signature
        MethodSignature methodSignature1 = (MethodSignature) joinPointMethodMetaData.getSignature();
        System.out.println("method signature:\t" + methodSignature1);

        //display the method arguments
        Object[] objects1 = joinPointMethodMetaData.getArgs();

        for (var arg : objects1) {
            System.out.println(arg);

            if (arg instanceof Account account){
                System.out.println("account name:\t" + account.getName());
                System.out.println("account level:\t" + account.getLevel());
            }
        }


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
