package com.company.ex3.bean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.stereotype.Component;

@Component
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@ToString
public class Car {

    private String name;

    @PostConstruct
    void setUp() {
        IO.println("setUp method called");
        this.name = "default car name";
    }

    @PreDestroy
    void tearDown() {
        IO.println("teadDown method called");
    }

}
