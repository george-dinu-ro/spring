package com.company.ex2.config;

import com.company.ex2.bean.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

@Configuration
@Import(AdditionalConfig.class)
public class RecursiveProjectConfig {

    @Bean(name = "dacia")
    Vehicle vehicle1() {
        return Vehicle.builder()
                .name("Dacia")
                .build();
    }

    @Bean(value = "renault")
    @Primary
    Vehicle vehicle2() {
        return Vehicle.builder()
                .name("Renault")
                .build();
    }

    @Bean({"citroen", "smallCar"})
    @Description("This is a vehicle bean")
    Vehicle vehicle3() {
        return Vehicle.builder()
                .name("Citroen")
                .build();
    }

}
