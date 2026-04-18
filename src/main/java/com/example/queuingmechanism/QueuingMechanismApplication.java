package com.example.queuingmechanism;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class QueuingMechanismApplication {

    public static void main(String[] args) {
        SpringApplication.run(QueuingMechanismApplication.class, args);
    }

}
