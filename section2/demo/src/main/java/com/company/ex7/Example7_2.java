package com.company.ex7;

import com.company.ex7.bean.lazy.LazySingletonService;
import com.company.ex7.config.LazyProjectConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example7_2 {

    private static final ApplicationContext CONTEXT = new AnnotationConfigApplicationContext(LazyProjectConfig.class);

    static void main() {
        startLazyApplicationContext();
        callLazySingleton();
    }

    private static void startLazyApplicationContext() {
        IO.println("startLazyApplicationContext");
    }

    private static void callLazySingleton() {
        IO.println("callLazySingleton");

        var service1 = CONTEXT.getBean(LazySingletonService.class);
        var service2 = CONTEXT.getBean(LazySingletonService.class);

        IO.println("Service1: " + service1);
        IO.println("Service2: " + service2);
        IO.println(service1 == service2);
    }

}
