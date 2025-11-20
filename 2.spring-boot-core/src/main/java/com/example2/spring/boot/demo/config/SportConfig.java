package com.example2.spring.boot.demo.config;

import com.example2.spring.boot.demo.common.Coach;
import com.example2.spring.boot.demo.common.SwimCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SportConfig {

    @Bean("aquatic") // @Bean ใช้กับ Method เพื่อไปเรียกใช้ @Autowired
    public Coach swimCoach(){
        return new SwimCoach();
    }
}
