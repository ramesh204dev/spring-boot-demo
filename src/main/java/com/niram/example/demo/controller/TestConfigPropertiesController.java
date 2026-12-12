package com.niram.example.demo.controller;

import com.niram.example.demo.config.EmployeeSubscription;
import com.niram.example.demo.config.StudentSubscription;
import com.niram.example.demo.service.TestConfigPropertiesService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
/*
   Constructor injection makes dependencies mandatory, allows fields to be final,
   prevents accidental reassignment,
   improves testability, and is the recommended approach in modern Spring applications.

   Bean Registration = Creating and storing objects in the Spring container.

   Dependency Injection = Providing those managed objects to other classes that need them.

   Spring first registers beans, then injects dependencies between those beans.
   That is the core of Spring's IoC (Inversion of Control) container.
 */
@RestController
@RequiredArgsConstructor
public class TestConfigPropertiesController {

    private final TestConfigPropertiesService testConfigPropertiesService;
    @GetMapping("/employee")
    public EmployeeSubscription getEmployeeSubscriptionData(){
        return testConfigPropertiesService.getEmployeeSubscriptionData();
    }

    @GetMapping("/student")
    public StudentSubscription getStudentSubscriptionData(){
        return testConfigPropertiesService.getStudentSubscription();
    }


}
