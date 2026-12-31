package com.company.ex4.config;

import com.company.ex4.bean.Person;
import com.company.ex4.bean.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

@Configuration
public class ProjectConfig {

    @Bean
    Vehicle vehicle() {
        return Vehicle.builder().name("Toyota").build();
    }

    @Bean
    @Description("Person with null vehicle")
    Person person1() {
        return Person.builder()
                .name("John")
                .build();
    }

    @Bean
    @Description("Person with vehicle called")
    Person person2() {
        return Person.builder()
                .name("John")
                .vehicle(this.vehicle())
                .build();
    }

    @Bean
    @Description("Person with vehicle injected")
    Person person3(Vehicle vehicle) {
        return Person.builder()
                .name("John").
                vehicle(vehicle)
                .build();
    }

}
