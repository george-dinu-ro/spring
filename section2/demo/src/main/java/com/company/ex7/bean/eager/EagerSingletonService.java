package com.company.ex7.bean.eager;

import jakarta.annotation.PostConstruct;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@NoArgsConstructor
@ToString
@Component
@Scope(BeanDefinition.SCOPE_SINGLETON)
public class EagerSingletonService {

    @PostConstruct
    void setUp() {
        IO.println("EagerSingletonService setUp");
    }

    public void doJob() {
        IO.println("EagerSingletonService doJob");
    }

}
