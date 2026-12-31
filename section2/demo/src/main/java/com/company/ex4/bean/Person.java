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
public class Person {

    private String name;

    private Vehicle vehicle;

    @PostConstruct
    void setUp() {
        IO.println("Person setUp");
    }

}
