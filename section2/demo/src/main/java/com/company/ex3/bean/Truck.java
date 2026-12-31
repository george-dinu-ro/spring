package com.company.ex3.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@ToString
public class Truck implements InitializingBean, DisposableBean {

    private String name;

    @Override
    public void afterPropertiesSet() {
        IO.println("afterPropertiesSet method called");
        this.name = "default truck name";
    }

    @Override
    public void destroy() throws Exception {
        IO.println("destroy method called");
    }

}
