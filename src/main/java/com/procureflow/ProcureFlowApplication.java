package com.procureflow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// This is the entry point of the whole application.
// When you run this file, Spring Boot starts an embedded server (Tomcat)
// and wires together every Controller, Service and Repository automatically.
@SpringBootApplication
public class ProcureFlowApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProcureFlowApplication.class, args);
    }
}
