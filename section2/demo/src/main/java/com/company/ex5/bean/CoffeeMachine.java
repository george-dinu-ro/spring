package com.company.ex5.bean;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
@ToString
public class CoffeeMachine {

    private final Coffe coffee;

    public CoffeeMachine(Coffe coffee) {
        this.coffee = coffee;
    }

}
