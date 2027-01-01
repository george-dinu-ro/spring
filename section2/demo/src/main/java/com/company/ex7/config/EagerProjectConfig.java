package com.company.ex7.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(value = "com.company.ex7.bean.eager")
public class EagerProjectConfig {
}
