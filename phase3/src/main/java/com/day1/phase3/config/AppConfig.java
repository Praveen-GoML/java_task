package com.day1.phase3.config;



import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;



@Configuration
public class AppConfig {



    @Bean
    public String applicationName() {

        return "Employee Management System";

    }



}