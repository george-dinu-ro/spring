package com.company.ex3;

import com.company.ex3.bean.Car;
import com.company.ex3.bean.Truck;
import com.company.ex3.bean.Vehicle;
import com.company.ex3.config.ProjectConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example3 {

    private static final ApplicationContext CONTEXT = new AnnotationConfigApplicationContext(ProjectConfig.class);

    static void main() {
        getVehicleUsingComponent();
        beanSetUpUsingAnnotation();
        beanSetUpUsingInterface();
    }

    private static void getVehicleUsingComponent() {
        IO.println("getVehicleUsingComponent");
        var vehicle = CONTEXT.getBean("vehicle", Vehicle.class);

        IO.println(vehicle);
        vehicle.getState();
    }

    private static void beanSetUpUsingAnnotation() {
        IO.println("beanSetUpUsingAnnotation");

        var car = CONTEXT.getBean("car", Car.class);
        IO.println(car);
    }

    private static void beanSetUpUsingInterface() {
        IO.println("beanSetUpUsingInterface");

        var truck = CONTEXT.getBean("truck", Truck.class);
        IO.println(truck);
    }

}
