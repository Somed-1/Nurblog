package com.somed.nurblog;

import org.springframework.boot.SpringApplication;

public class TestNurblogApplication {

    public static void main(String[] args) {
        SpringApplication.from(NurblogApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
