package com.company.ex1;

import com.company.ex1.bean.Vehicle;
import com.company.ex1.config.ProjectConfig;
import org.springframework.beans.factory.NoUniqueBeanDefinitionException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example1Class {

    private static final ApplicationContext CONTEXT = new AnnotationConfigApplicationContext(ProjectConfig.class);

    static void main() {
        multiVehiclesIdentifyVehicle();
        multiVehiclesException();
    }

    private static void multiVehiclesIdentifyVehicle() {
        IO.println("MultiVehiclesIdentifyVehicle");

        var dacia = CONTEXT.getBean("vehicle1", Vehicle.class);
        IO.println(dacia);
    }

    private static void multiVehiclesException() {
        IO.println("multiVehiclesException");

        try {
            var vehicle = CONTEXT.getBean(Vehicle.class);

        } catch (NoUniqueBeanDefinitionException e) {
            e.printStackTrace();
        }
    }

}
