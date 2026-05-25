package com.seha.aop.dao;

import com.seha.aop.Account;

public interface AccountDAO {

    void addAccount(Account account, boolean vipFlag);

    boolean doWork();
}
