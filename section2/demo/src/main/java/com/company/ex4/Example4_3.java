package com.company.ex4;

import com.company.ex4.bean.CarWithBeanDependencyOnField;
import com.company.ex4.bean.Engine;
import com.company.ex4.config.CarConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example4_3 {

    private static final AnnotationConfigApplicationContext CONTEXT = new AnnotationConfigApplicationContext(CarConfig.class);

    static void main() {
        showEngine();
        showCarWithBeanDependencyOnField();
    }

    private static void showEngine() {
        IO.println("showEngine");

        var engine = CONTEXT.getBean(Engine.class);
        IO.println(engine);
    }

    private static void showCarWithBeanDependencyOnField() {
        IO.println("showCarWithBeanDependencyOnField");

        var car = CONTEXT.getBean(CarWithBeanDependencyOnField.class);
        IO.println(car);
    }

}
