package com.company.ex4.bean;

import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
@ToString
public class CarWithBeanDependencyOnConstructor {

    private String name;

    private final Engine engine;

    public CarWithBeanDependencyOnConstructor(Engine engine) {
        this.engine = engine;
    }

    @PostConstruct
    void setUp() {
        this.name = "Toyota";
    }

}
