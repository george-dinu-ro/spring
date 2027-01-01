package com.company.ex6.beans;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@ToString
public class Vehicle {

    private String name;

    private Engine engine;

    public Vehicle(Engine engine) {
        this.engine = engine;
    }

}
