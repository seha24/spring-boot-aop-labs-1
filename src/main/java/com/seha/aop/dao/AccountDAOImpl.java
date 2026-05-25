package com.seha.aop.dao;

import com.seha.aop.Account;
import org.springframework.stereotype.Repository;

import java.text.SimpleDateFormat;
import java.util.Date;

@Repository
public class AccountDAOImpl implements AccountDAO{

    @Override
    public void addAccount(Account account) {

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MMMM-dd HH:mm:ss");
        System.out.println(getClass() + " - " + "new account is added in DB - " + dateFormat.format(new Date(System.currentTimeMillis())));
    }


}
