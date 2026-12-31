package com.company.ex2;

import com.company.ex2.bean.Vehicle;
import com.company.ex2.config.AdditionalConfig;
import com.company.ex2.config.ProjectConfig;
import com.company.ex2.config.RecursiveProjectConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example2 {

    private static final ApplicationContext MULTI_CONFIG_CONTEXT = new AnnotationConfigApplicationContext(ProjectConfig.class, AdditionalConfig.class);

    private static final ApplicationContext RECURSIVE_CONTEXT = new AnnotationConfigApplicationContext(RecursiveProjectConfig.class);

    static void main() {
        identifyVehicleByNameAndType();
        identifyVehicleByName();
        identifyMultiNameBeanVehicleByNameAndType();
        ideintifyDefaultBean();
        multiConfigFileLoader();
        recursiveConfigFileLoader();
    }

    private static void identifyVehicleByNameAndType() {
        IO.println("multiVehiclesIdentifyVehicleByNameAndType");

        var dacia = MULTI_CONFIG_CONTEXT.getBean("dacia", Vehicle.class);
        IO.println(dacia);
    }

    private static void identifyVehicleByName() {
        IO.println("multiVehiclesIdentifyVehicleByName");

        var renault = (Vehicle) MULTI_CONFIG_CONTEXT.getBean("renault");
        IO.println(renault);
    }

    private static void identifyMultiNameBeanVehicleByNameAndType() {
        IO.println("multiVehiclesIdentifyMultiNameBeanVehicleByNameAndType");

        var citroen1 = MULTI_CONFIG_CONTEXT.getBean("citroen", Vehicle.class);
        IO.println(citroen1);

        var citroen2 = MULTI_CONFIG_CONTEXT.getBean("smallCar", Vehicle.class);
        IO.println(citroen2);
    }

    private static void ideintifyDefaultBean() {
        IO.println("ideintifyDefaultBean");

        var vehicle = MULTI_CONFIG_CONTEXT.getBean(Vehicle.class);
        IO.println(vehicle);
    }

    private static void multiConfigFileLoader() {
        IO.println("multiConfigFileLoader");

        var vehicle = MULTI_CONFIG_CONTEXT.getBean(Vehicle.class);
        IO.println(vehicle);

        var helloWorld = MULTI_CONFIG_CONTEXT.getBean("helloWorld", String.class);
        IO.println(helloWorld);
    }

    private static void recursiveConfigFileLoader() {
        IO.println("recursiveConfigFileLoader");

        var vehicle = RECURSIVE_CONTEXT.getBean(Vehicle.class);
        IO.println(vehicle);

        var helloWorld = RECURSIVE_CONTEXT.getBean("helloWorld", String.class);
        IO.println(helloWorld);
    }

}
