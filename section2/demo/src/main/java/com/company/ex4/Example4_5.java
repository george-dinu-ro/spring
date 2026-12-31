package com.company.ex4;

import com.company.ex4.bean.CarWithBeanDependencyOnConstructor;
import com.company.ex4.bean.Engine;
import com.company.ex4.config.CarConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example4_5 {

    private static final AnnotationConfigApplicationContext CONTEXT = new AnnotationConfigApplicationContext(CarConfig.class);

    static void main() {
        showEngine();
        showCarWithBeanDependencyOnConstructor();
    }

    private static void showEngine() {
        IO.println("showEngine");

        var engine = CONTEXT.getBean(Engine.class);
        IO.println(engine);
    }

    private static void showCarWithBeanDependencyOnConstructor() {
        IO.println("showCarWithBeanDependencyOnConstructor");

        var car = CONTEXT.getBean(CarWithBeanDependencyOnConstructor.class);
        IO.println(car);
    }

}
