package com.example2.spring.boot.demo.common;

import org.springframework.stereotype.Component;

//implements คือการบอกว่า คลาสนี้จะทำตามสิ่งที่ Interface Coach กำหนด
@Component
public class BaseballCoach implements Coach {
    @Override
    public String getDailyWorkout() {
        return "Spend 30 min. in batting practice";
    }
}
