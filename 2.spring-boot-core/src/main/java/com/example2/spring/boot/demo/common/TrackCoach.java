package com.example2.spring.boot.demo.common;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component  // ใช้กับ class เพื่อไปเรียกใช้ @Autowired
public class TrackCoach implements Coach{
    @Override
    public String getDailyWorkout() {
        return "run 5km.";
    }
}
