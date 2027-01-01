package com.company.ex6.config;

import com.company.ex6.beans.Bike;
import com.company.ex6.beans.Engine;
import com.company.ex6.beans.Vehicle;
import org.springframework.beans.factory.BeanRegistrar;
import org.springframework.beans.factory.BeanRegistry;
import org.springframework.core.env.Environment;

import java.util.Random;

public class CustomBeanRegistrar implements BeanRegistrar {

    @Override
    public void register(BeanRegistry registry, Environment env) {
        var randomNumber = new Random().nextInt(10);
        IO.println("Generated number: " + randomNumber);

        if (randomNumber % 2 == 0) {
            registry.registerBean(
                    "engine",
                    Engine.class,
                    spec -> spec.supplier(
                            _ -> Engine.builder()
                                    .type("diesel")
                                    .build()));
            registry.registerBean(
                    "vehicle",
                    Vehicle.class,
                    spec -> spec.supplier(
                            context -> Vehicle.builder()
                                    .name("Toyota")
                                    .engine(context.bean(Engine.class))
                                    .build()));
        } else {
            registry.registerBean(
                    "bike",
                    Bike.class,
                    spec -> spec.supplier(
                            _ -> Bike.builder()
                                    .name("Honda")
                                    .build()));
        }
    }

}
