package com.seha.aop.dao;

import com.seha.aop.Account;
import org.springframework.stereotype.Repository;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Repository
public class AccountDAOImpl implements AccountDAO{

    private String name;
    private String serviceCode;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MMMM-dd HH:mm:ss");

    @Override
    public String getName() {
        System.out.println(getClass() + " - " + "new account getName() - ");
        return name;
    }

    @Override
    public void setName(String name) {
        System.out.println(getClass() + " - " + "new account setName() - ");
        this.name = name;
    }

    @Override
    public String getServiceCode() {
        System.out.println(getClass() + " - " + "new account getServiceCode() - ");
        return serviceCode;
    }

    @Override
    public void setServiceCode(String serviceCode) {
        System.out.println(getClass() + " - " + "new account setServiceCode() - ");
        this.serviceCode = serviceCode;
    }

    @Override
    public void addAccount(Account account, boolean vipFlag) {
        System.out.println(getClass() + " - " + "new account is added in DB - " + dateFormat.format(new Date(System.currentTimeMillis())));
    }

    @Override
    public boolean doWork() {
        System.out.println(getClass() + " - " + " doWork() - " + dateFormat.format(new Date(System.currentTimeMillis())));
        return false;
    }

    @Override
    public List<Account> findAccounts() {
        /*
        var accounts1 =  new ArrayList<Account>();

        accounts1.add(new Account("Henry","silver"));
        accounts1.add(new Account("Thomas","platinum"));
        accounts1.add(new Account("William","gold"));

        return accounts1;
        */

        return findAccounts(false);
    }

    @Override
    public List<Account> findAccounts(boolean exceptionTrigger) {

        //throw exception on purpose
        if (exceptionTrigger){
            throw new RuntimeException("exception triggered on purpose!");
        }

        var accounts1 =  new ArrayList<Account>();

        accounts1.add(new Account("Henry","silver"));
        accounts1.add(new Account("Thomas","platinum"));
        accounts1.add(new Account("William","gold"));

        return accounts1;

    }

    @Override
    public String toString() {
        return "AccountDAOImpl{" +
                "name='" + name + '\'' +
                ", serviceCode='" + serviceCode + '\'' +
                '}';
    }
}
