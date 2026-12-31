package com.company.ex5;

import com.company.ex5.bean.CoffeeMachine;
import com.company.ex5.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example5 {

    private static final AnnotationConfigApplicationContext CONTEXT = new AnnotationConfigApplicationContext(ProjectConfig.class);

    static void main() {
        usingPrimaryToAvoidException();
    }

    private static void usingPrimaryToAvoidException() {
        IO.println("usingPrimaryToAvoidException");

        var coffeeMachine = CONTEXT.getBean(CoffeeMachine.class);
        IO.println(coffeeMachine);
    }

}
