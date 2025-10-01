package com.gfg.employeaap.controller;

import com.gfg.employeaap.entity.Employee;
import com.gfg.employeaap.response.EmployeeResponse;
import com.gfg.employeaap.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class EmployeeController {
    
    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/employees/{id}")
    private ResponseEntity<EmployeeResponse> getEmployeeDetails(@PathVariable("id") Long id) {
        EmployeeResponse employee = employeeService.getEmployeeById(id);
        return ResponseEntity.status(HttpStatus.OK).body(employee);
    }

    // Get all employees
//    @GetMapping
//    public ResponseEntity<EmployeeResponse> getAllEmployees() {
//        try {
//            List<Employee> employees = employeeService.getAllEmployees();
//            return ResponseEntity.ok(EmployeeResponse.success("Employees retrieved successfully", employees));
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(EmployeeResponse.error("Error retrieving employees: " + e.getMessage()));
//        }
//    }
    
    // Get employee by ID
//    @GetMapping("/{id}")
//    public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable Long id) {
//        try {
//            Optional<Employee> employee = employeeService.getEmployeeById(id);
//            if (employee.isPresent()) {
//                return ResponseEntity.ok(EmployeeResponse.success("Employee found", employee.get()));
//            } else {
//                return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                        .body(EmployeeResponse.error("Employee not found with id: " + id));
//            }
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(EmployeeResponse.error("Error retrieving employee: " + e.getMessage()));
//        }
//    }
    
    // Get employee by email
//    @GetMapping("/email/{email}")
//    public ResponseEntity<EmployeeResponse> getEmployeeByEmail(@PathVariable String email) {
//        try {
//            Optional<Employee> employee = employeeService.getEmployeeByEmail(email);
//            if (employee.isPresent()) {
//                return ResponseEntity.ok(EmployeeResponse.success("Employee found", employee.get()));
//            } else {
//                return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                        .body(EmployeeResponse.error("Employee not found with email: " + email));
//            }
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(EmployeeResponse.error("Error retrieving employee: " + e.getMessage()));
//        }
//    }
    
    // Get employees by age
//    @GetMapping("/age/{age}")
//    public ResponseEntity<EmployeeResponse> getEmployeesByAge(@PathVariable Integer age) {
//        try {
//            List<Employee> employees = employeeService.getEmployeesByAge(age);
//            return ResponseEntity.ok(EmployeeResponse.success("Employees retrieved successfully", employees));
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(EmployeeResponse.error("Error retrieving employees: " + e.getMessage()));
//        }
//    }
    
    // Search employees by name
//    @GetMapping("/search")
//    public ResponseEntity<EmployeeResponse> searchEmployeesByName(@RequestParam String name) {
//        try {
//            List<Employee> employees = employeeService.getEmployeesByNameContaining(name);
//            return ResponseEntity.ok(EmployeeResponse.success("Search results", employees));
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(EmployeeResponse.error("Error searching employees: " + e.getMessage()));
//        }
//    }
    
    
    // Create new employee
//    @PostMapping
//    public ResponseEntity<EmployeeResponse> createEmployee(@RequestBody Employee employee) {
//        try {
//            Employee createdEmployee = employeeService.createEmployee(employee);
//            return ResponseEntity.status(HttpStatus.CREATED)
//                    .body(EmployeeResponse.success("Employee created successfully", createdEmployee));
//        } catch (RuntimeException e) {
//            return ResponseEntity.status(HttpStatus.CONFLICT)
//                    .body(EmployeeResponse.error(e.getMessage()));
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(EmployeeResponse.error("Error creating employee: " + e.getMessage()));
//        }
//    }
    
    // Update employee
//    @PutMapping("/{id}")
//    public ResponseEntity<EmployeeResponse> updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
//        try {
//            Employee updatedEmployee = employeeService.updateEmployee(id, employee);
//            return ResponseEntity.ok(EmployeeResponse.success("Employee updated successfully", updatedEmployee));
//        } catch (RuntimeException e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                    .body(EmployeeResponse.error(e.getMessage()));
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(EmployeeResponse.error("Error updating employee: " + e.getMessage()));
//        }
//    }
    
    // Delete employee
//    @DeleteMapping("/{id}")
//    public ResponseEntity<EmployeeResponse> deleteEmployee(@PathVariable Long id) {
//        try {
//            employeeService.deleteEmployee(id);
//            return ResponseEntity.ok(EmployeeResponse.success("Employee deleted successfully"));
//        } catch (RuntimeException e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                    .body(EmployeeResponse.error(e.getMessage()));
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(EmployeeResponse.error("Error deleting employee: " + e.getMessage()));
//        }
//    }
    
    // Get employee count
//    @GetMapping("/count")
//    public ResponseEntity<EmployeeResponse> getEmployeeCount() {
//        try {
//            long count = employeeService.getEmployeeCount();
//            return ResponseEntity.ok(EmployeeResponse.success("Employee count retrieved", count));
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(EmployeeResponse.error("Error getting employee count: " + e.getMessage()));
//        }
//    }
    
}