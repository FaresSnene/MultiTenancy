package org.rta.multitenancy;

import org.springframework.boot.SpringApplication;

public class TestMultiTenancyApplication {

    public static void main(String[] args) {
        SpringApplication.from(MultiTenancyApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
