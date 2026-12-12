package com.niram.example.demo.service;

import com.niram.example.demo.config.EmployeeSubscription;
import com.niram.example.demo.config.StudentSubscription;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
/*
   @Service, @Repository, @Controller, and @RestController are specialized forms of @Component.
   They all register beans, but express the bean's role in the application. @Repository additionally enables exception translation. @Bean is different because it registers an object returned from a method,
    which is useful for third-party classes and custom configuration.


    Technically, These are all stereotypes of @Component all of these except @Bean are ways to register a bean.
    But they also give Spring and developers semantic meaning about the bean's role.
 */
@Service
@RequiredArgsConstructor
public class TestConfigPropertiesService {
    private final EmployeeSubscription employeeSubscription;
    private final StudentSubscription studentSubscription;

    public EmployeeSubscription getEmployeeSubscriptionData(){
        return employeeSubscription;
    }

    public StudentSubscription getStudentSubscription() {
        return studentSubscription;
    }
}
