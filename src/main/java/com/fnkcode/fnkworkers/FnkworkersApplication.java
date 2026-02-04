package com.fnkcode.fnkworkers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class FnkworkersApplication {

    public static void main(String[] args) {
        SpringApplication.run(FnkworkersApplication.class, args);
    }

}
