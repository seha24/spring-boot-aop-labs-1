package com.seha.aop.dao;

import org.springframework.stereotype.Repository;

import java.text.SimpleDateFormat;
import java.util.Date;

@Repository
public class MembershipDAOImpl implements MembershipDAO{

    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MMMM-dd HH:mm:ss");


    @Override
    public void addAccount() {
        System.out.println(getClass() + " - " + "new membership is added in DB - " + dateFormat.format(new Date(System.currentTimeMillis())));
    }

    @Override
    public void sleep(int hours) {
        System.out.println(getClass() + " - " + " sleep() " + hours + " hours - " + dateFormat.format(new Date(System.currentTimeMillis())));
    }
}
