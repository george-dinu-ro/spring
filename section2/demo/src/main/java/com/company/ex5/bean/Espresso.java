package com.company.ex5.bean;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("espresso")
@Primary
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Espresso implements Coffe {

    @Override
    public String getType() {
        return "Espresso";
    }

}
