package com.company.ex2;

import com.company.ex2.bean.Vehicle;
import com.company.ex2.config.ProjectConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example2 {

    private static final ApplicationContext CONTEXT = new AnnotationConfigApplicationContext(ProjectConfig.class);

    static void main() {
        identifyVehicleByNameAndType();
        identifyVehicleByName();
        identifyMultiNameBeanVehicleByNameAndType();
        ideintifyDefaultBean();
    }

    private static void identifyVehicleByNameAndType() {
        IO.println("multiVehiclesIdentifyVehicleByNameAndType");

        var dacia = CONTEXT.getBean("dacia", Vehicle.class);
        IO.println(dacia);
    }

    private static void identifyVehicleByName() {
        IO.println("multiVehiclesIdentifyVehicleByName");

        var renault = (Vehicle) CONTEXT.getBean("renault");
        IO.println(renault);
    }

    private static void identifyMultiNameBeanVehicleByNameAndType() {
        IO.println("multiVehiclesIdentifyMultiNameBeanVehicleByNameAndType");

        var citroen1 = CONTEXT.getBean("citroen", Vehicle.class);
        IO.println(citroen1);

        var citroen2 = CONTEXT.getBean("smallCar", Vehicle.class);
        IO.println(citroen2);
    }

    private static void ideintifyDefaultBean() {
        IO.println("ideintifyDefaultBean");

        var vehicle = CONTEXT.getBean(Vehicle.class);
        IO.println(vehicle);
    }

}
