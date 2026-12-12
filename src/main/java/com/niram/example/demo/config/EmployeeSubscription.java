package com.niram.example.demo.config;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "kinley")
public class EmployeeSubscription {
    private String clientId;
    private String clientSecret;
}
