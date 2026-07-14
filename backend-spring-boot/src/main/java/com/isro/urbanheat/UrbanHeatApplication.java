package com.isro.urbanheat;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class UrbanHeatApplication {

    public static void main(String[] args) {
        SpringApplication.run(UrbanHeatApplication.class, args);
    }
}

