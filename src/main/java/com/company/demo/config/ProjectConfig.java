package com.company.demo.config;

import com.company.demo.bean.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProjectConfig {

    @Bean
    Vehicle vehicle() {
        return Vehicle.builder()
                .name("Dacia")
                .build();
    }

    @Bean
    String helloWorld() {
        return "Hello World";
    }

    @Bean
    Integer newYear() {
        return 2027;
    }

}
