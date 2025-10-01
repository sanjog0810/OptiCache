package com.example.opticacheapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class OpticacheApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(OpticacheApiApplication.class, args);
    }

}
