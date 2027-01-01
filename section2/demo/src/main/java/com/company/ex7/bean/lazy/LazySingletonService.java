package com.company.ex7.bean.lazy;

import jakarta.annotation.PostConstruct;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@NoArgsConstructor
@ToString
@Component
@Scope(BeanDefinition.SCOPE_SINGLETON)
@Lazy
public class LazySingletonService {

    @PostConstruct
    void setUp() {
        IO.println("LazySingletonService setUp");
    }

}
