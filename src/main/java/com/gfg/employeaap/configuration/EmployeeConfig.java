package com.gfg.employeaap.configuration;

import com.gfg.employeaap.entity.Employee;
import com.gfg.employeaap.repository.EmployeeRepo;
import org.modelmapper.ModelMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Configuration
public class EmployeeConfig {


    @Bean
    public ModelMapper modelMapperBean() {
        return new ModelMapper();
    }

    @Bean
    public RestTemplate restTemplateBean() {
        return new RestTemplate();
    }

    @Bean
    CommandLineRunner commandLineRunner(EmployeeRepo employeeRepo) {
        return args -> {
            // Check if employees already exist to avoid duplicates
            if (employeeRepo.count() == 0) {
                Employee john = new Employee(
                    "John Doe",
                    "john.doe@example.com",
                    30
                );
                
                Employee jane = new Employee(
                    "Jane Smith",
                    "jane.smith@example.com", 
                    25
                );
                
                Employee mike = new Employee(
                    "Mike Johnson",
                    "mike.johnson@example.com",
                    28
                );
                
                Employee sarah = new Employee(
                    "Sarah Williams",
                    "sarah.williams@example.com",
                    32
                );
                
                Employee david = new Employee(
                    "David Brown",
                    "david.brown@example.com",
                    35
                );
                
                employeeRepo.saveAll(
                    List.of(john, jane, mike, sarah, david)
                );
                
                System.out.println("Sample employee data initialized successfully!");
            }
        };
    }
}
