package com.seha.aop.dao;

import com.seha.aop.Account;
import org.springframework.stereotype.Repository;

import java.text.SimpleDateFormat;
import java.util.Date;

@Repository
public class AccountDAOImpl implements AccountDAO{

    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MMMM-dd HH:mm:ss");

    @Override
    public void addAccount(Account account, boolean vipFlag) {
        System.out.println(getClass() + " - " + "new account is added in DB - " + dateFormat.format(new Date(System.currentTimeMillis())));
    }

    @Override
    public boolean doWork() {
        System.out.println(getClass() + " - " + " doWork() - " + dateFormat.format(new Date(System.currentTimeMillis())));
        return false;
    }
}
