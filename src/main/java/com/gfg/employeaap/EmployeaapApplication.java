package com.gfg.employeaap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeaapApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmployeaapApplication.class, args);
        System.out.println("Employee Management Application started successfully!");
        System.out.println("API endpoints available at: http://localhost:8080/api/employees");
    }

}