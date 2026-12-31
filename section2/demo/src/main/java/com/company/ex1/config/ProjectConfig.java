package com.company.ex1.config;

import com.company.ex1.bean.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProjectConfig {

    @Bean
    Vehicle vehicle1() {
        return Vehicle.builder()
                .name("Dacia")
                .build();
    }

    @Bean
    Vehicle vehicle2() {
        return Vehicle.builder()
                .name("Renault")
                .build();
    }

    @Bean
    Vehicle vehicle3() {
        return Vehicle.builder()
                .name("Citroen")
                .build();
    }

}
