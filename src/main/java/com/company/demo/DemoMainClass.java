package com.company.demo;

import com.company.demo.bean.Vehicle;
import com.company.demo.config.ProjectConfig;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.math.BigDecimal;

public class DemoMainClass {

    private static final ApplicationContext CONTEXT = new AnnotationConfigApplicationContext(ProjectConfig.class);

    static void main() {
        notManagedVehicle();
        managedVehicle();
        restOfManagedBeans();
        notExistingBean();
    }

    private static void notManagedVehicle() {
        IO.println("Not managed vehicle");

        var vehicle = Vehicle.builder().name("Renault").build();
        IO.println(vehicle);
    }

    private static void managedVehicle() {
        IO.println("Managed vehicle");

        IO.println("Called by bean type");
        var vehicle1 = CONTEXT.getBean(Vehicle.class);
        IO.println(vehicle1);

        IO.println("Called by bean name");
        var vehicle2 = (Vehicle) CONTEXT.getBean("vehicle");
        IO.println(vehicle2);

        IO.println("Called by bean name and type");
        var v3 = CONTEXT.getBean("vehicle", Vehicle.class);
        IO.println(v3);
    }

    private static void restOfManagedBeans() {
        IO.println("Rest of managed beans");

        var helloWorld = CONTEXT.getBean(String.class);
        IO.println(helloWorld);

        var newYear = CONTEXT.getBean(Integer.class);
        IO.println(newYear);
    }

    private static void notExistingBean() {
        try {
            CONTEXT.getBean(BigDecimal.class);

        } catch (NoSuchBeanDefinitionException e) {
            e.printStackTrace();
        }
    }

}
