package com.company.ex3;

import com.company.ex3.bean.Vehicle;
import com.company.ex3.config.ProjectConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example3 {

    private static final ApplicationContext CONTEXT = new AnnotationConfigApplicationContext(ProjectConfig.class);

    static void main() {
        getVehicleUsingComponent();
    }

    private static void getVehicleUsingComponent() {
        var vehicle = CONTEXT.getBean("vehicle", Vehicle.class);
        IO.println(vehicle);
        vehicle.getState();
    }

}
