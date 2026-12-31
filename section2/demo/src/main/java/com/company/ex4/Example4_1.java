package com.company.ex4;

import com.company.ex4.bean.Person;
import com.company.ex4.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example4_1 {

    private static final AnnotationConfigApplicationContext CONTEXT = new AnnotationConfigApplicationContext(ProjectConfig.class);

    static void main() {
        showPersonWithoutVehicle();
        showPersonWithVehicleCalled();
        showPersonWithVehicleInjected();
    }

    private static void showPersonWithoutVehicle() {
        IO.println("PersonWithoutVehicle");

        var person = CONTEXT.getBean("person1", Person.class);
        System.out.println(person);
    }

    private static void showPersonWithVehicleCalled() {
        IO.println("PersonWithVehicleCalled");

        var person = CONTEXT.getBean("person2", Person.class);
        System.out.println(person);
    }

    private static void showPersonWithVehicleInjected() {
        IO.println("PersonWithVehicleInjected");

        var person = CONTEXT.getBean("person3", Person.class);
        System.out.println(person);
    }

}
