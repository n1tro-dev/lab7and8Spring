package org.example.springlab.lab7javaspring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class Lab7javaSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(Lab7javaSpringApplication.class, args);
    }

}
