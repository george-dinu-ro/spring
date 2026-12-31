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
@Setter
@ToString
public class CarWithBeanDependencyOnField {

    private String name;

    @Autowired
    private Engine engine;

    @PostConstruct
    void setUp() {
        this.name = "Toyota";
    }

}
