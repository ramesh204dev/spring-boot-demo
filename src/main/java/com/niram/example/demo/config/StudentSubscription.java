package com.niram.example.demo.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
/*
    We didn't use @Component to register this class with spring
    we used @EnableConfigurationProperties in @SpringBootApplication or any componentScanning layer to register bean
    maps the key starts with student-kinley to our java class
    using getter and setter 
 */
@Data
@ConfigurationProperties(prefix = "student-kinley")
public class StudentSubscription {
    private String id;
    private String secret;
}
