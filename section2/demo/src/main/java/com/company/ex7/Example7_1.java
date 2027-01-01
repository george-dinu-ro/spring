package com.company.ex7;

import com.company.ex7.bean.eager.EagerSingletonService;
import com.company.ex7.config.EagerProjectConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example7_1 {

    private static final ApplicationContext CONTEXT = new AnnotationConfigApplicationContext(EagerProjectConfig.class);

    static void main() {
        startEagerApplicationContext();
        callEagerSingleton();
    }

    private static void startEagerApplicationContext() {
        IO.println("startEagerApplicationContext");
    }

    private static void callEagerSingleton() {
        IO.println("callEagerSingleton");

        var service1 = CONTEXT.getBean(EagerSingletonService.class);
        var service2 = CONTEXT.getBean(EagerSingletonService.class);

        IO.println("Service1: " + service1);
        IO.println("Service2: " + service2);
        IO.println(service1 == service2);
    }

}
