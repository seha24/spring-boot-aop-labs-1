package com.seha.aop.dao;

import com.seha.aop.Account;

import java.util.List;

public interface AccountDAO {

    public String getName();
    public void setName(String name);
    public String getServiceCode();
    public void setServiceCode(String serviceCode);

    void addAccount(Account account, boolean vipFlag);
    boolean doWork();

    List<Account> findAccounts();

    List<Account> findAccounts(boolean exceptionTrigger);
}
