package com.seha.aop.dao;

import com.seha.aop.Account;
import org.springframework.stereotype.Repository;

import java.text.SimpleDateFormat;
import java.util.Date;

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
    public String toString() {
        return "AccountDAOImpl{" +
                "name='" + name + '\'' +
                ", serviceCode='" + serviceCode + '\'' +
                '}';
    }
}
