package com.company.ex4.bean;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@ToString
public class CarWithBeanDependencyOnSetter {

    private String name;

    private Engine engine;

    @PostConstruct
    void setUp() {
        this.name = "Toyota";
    }

    @Autowired
    public void setEngine(Engine engine) {
        this.engine = engine;
    }

}
