package com.company.ex6;

import com.company.ex6.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example6 {

    private static final AnnotationConfigApplicationContext CONTEXT = new AnnotationConfigApplicationContext(ProjectConfig.class);

    static void main() {
        if (CONTEXT.containsBean("engine")) {
            var engine = CONTEXT.getBean("engine");
            IO.println(engine);
        }

        if (CONTEXT.containsBean("vehicle")) {
            var vehicle = CONTEXT.getBean("vehicle");
            IO.println(vehicle);
        }

        if (CONTEXT.containsBean("bike")) {
            var bike = CONTEXT.getBean("bike");
            IO.println(bike);
        }
    }

}
