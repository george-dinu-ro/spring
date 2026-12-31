package com.company.ex5.bean;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
@ToString(callSuper = true)
public class ModernCoffeeMachine extends CoffeeMachine {

    public ModernCoffeeMachine(@Qualifier("cappuccino") Coffe coffee) {
        super(coffee);
    }

}
