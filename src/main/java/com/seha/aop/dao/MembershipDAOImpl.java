package com.seha.aop.dao;

import org.springframework.stereotype.Repository;

import java.text.SimpleDateFormat;
import java.util.Date;

@Repository
public class MembershipDAOImpl implements MembershipDAO{

    @Override
    public void addAccount() {

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MMMM-dd HH:mm:ss");
        System.out.println(getClass() + " - " + "new membership is added in DB - " + dateFormat.format(new Date(System.currentTimeMillis())));
    }

}
