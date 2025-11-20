package com.aopdemo.service;

import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service

/** Service ที่เอาไว้จำลองงานที่ใช้เวลานาน (delay 5 วินาที)
 * เพื่อใช้ทดสอบ AOP โดยเฉพาะ โดยเฉพาะ @Around ที่ใช้จับเวลา (measure execution time)**/

public class TrafficFortuneServiceImpl implements TrafficFortuneService{
    @Override
    public String getFortune() {
        try {
            TimeUnit.SECONDS.sleep(5);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return "Expect heavy traffic this morning";
    }

    @Override
    public String getFortune(boolean tripWire) {
        if (tripWire){
            throw new RuntimeException("Major accident! Highway is closed");
        }
        else {
            return getFortune();
        }
    }
}
