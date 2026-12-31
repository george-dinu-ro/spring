package com.company.ex4.bean;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Vehicle {

    private String name;

    @PostConstruct
    void setUp() {
        IO.println("Vehicle setUp");
    }

}


