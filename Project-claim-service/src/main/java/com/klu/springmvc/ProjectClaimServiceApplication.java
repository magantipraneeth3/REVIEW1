package com.klu.springmvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class ProjectClaimServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProjectClaimServiceApplication.class, args);
    }
}