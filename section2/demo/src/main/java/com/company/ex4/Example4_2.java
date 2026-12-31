package com.company.ex4;

import com.company.ex4.bean.CarWithoutEngine;
import com.company.ex4.bean.Engine;
import com.company.ex4.config.CarConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example4_2 {

    private static final AnnotationConfigApplicationContext CONTEXT = new AnnotationConfigApplicationContext(CarConfig.class);

    static void main() {
        showEngine();
        showCarWithoutEngine();
    }

    private static void showEngine() {
        IO.println("showEngine");

        var engine = CONTEXT.getBean(Engine.class);
        IO.println(engine);
    }

    private static void showCarWithoutEngine() {
        IO.println("showCarWithoutEngine");

        var car = CONTEXT.getBean(CarWithoutEngine.class);
        IO.println(car);
    }

}
