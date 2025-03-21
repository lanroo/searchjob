package com.example.empregofacil;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class EmpregoFacilApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmpregoFacilApplication.class, args);
    }
} 