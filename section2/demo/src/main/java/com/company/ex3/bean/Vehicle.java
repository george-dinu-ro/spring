package com.company.ex3.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.stereotype.Component;

@Component
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Vehicle {

    private String name;

    public void getState() {
        IO.println("Inside Vehicle");
    }

}


