package com.example2.spring.boot.demo.common;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
//@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE) //ทุกครั้งที่มีการขอ bean นี้ ให้สร้าง instance ใหม่เสมอ
public class CricketCoach implements Coach {
    @Override
    public String getDailyWorkout() {
        return "100 push-ups";
    }
}
