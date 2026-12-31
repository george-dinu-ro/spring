package com.company.ex2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AdditionalConfig {

    @Bean
    String helloWorld() {
        return "Hello World";
    }

}
