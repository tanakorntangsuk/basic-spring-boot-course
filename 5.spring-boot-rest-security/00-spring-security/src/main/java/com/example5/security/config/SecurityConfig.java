package com.example5.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class SecurityConfig {

    @Bean //เข้ารหัส password
    public static PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
