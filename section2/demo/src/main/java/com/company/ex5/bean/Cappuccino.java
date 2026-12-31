package com.company.ex5.bean;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.stereotype.Component;

@Component("cappuccino")
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Cappuccino implements Coffe {

    @Override
    public String getType() {
        return "Cappuccino";
    }

}
