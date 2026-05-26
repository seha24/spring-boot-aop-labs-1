package com.seha.aop.service;


import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class TrafficFortuneServiceImpl implements TrafficFortuneService{

    @Override
    public String getFortune() {

        //simulate a delay
        try {
            TimeUnit.SECONDS.sleep(5);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        //return a fortune
        return "traffic!";
    }

    @Override
    public String getFortune(boolean exceptionTrigger) {

        if (exceptionTrigger) throw new RuntimeException("highway is closed!");

        //return a fortune
        //return "traffic!";
        return getFortune();

    }
}
