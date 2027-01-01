package com.company.ex6.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import(CustomBeanRegistrar.class)
public class ProjectConfig {
}
