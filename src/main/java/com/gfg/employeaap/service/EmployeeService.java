package com.gfg.employeaap.service;

import com.gfg.employeaap.entity.Employee;
import com.gfg.employeaap.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    
    @Autowired
    private EmployeeRepo employeeRepo;
    
    // Get all employees
    public List<Employee> getAllEmployees() {
        return employeeRepo.findAll();
    }
    
    // Get employee by ID
    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepo.findById(id);
    }
    
    // Get employee by email
    public Optional<Employee> getEmployeeByEmail(String email) {
        return employeeRepo.findByEmail(email);
    }
    
    // Get employees by age
    public List<Employee> getEmployeesByAge(Integer age) {
        return employeeRepo.findByAge(age);
    }
    
    // Get employees by name containing
    public List<Employee> getEmployeesByNameContaining(String name) {
        return employeeRepo.findByNameContaining(name);
    }
    
    // Create new employee
    public Employee createEmployee(Employee employee) {
        // Check if email already exists
        if (employeeRepo.existsByEmail(employee.getEmail())) {
            throw new RuntimeException("Employee with email " + employee.getEmail() + " already exists");
        }
        return employeeRepo.save(employee);
    }
    
    // Update employee
    public Employee updateEmployee(Long id, Employee employeeDetails) {
        Employee employee = employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        
        // Check if email is being changed and if new email already exists
        if (!employee.getEmail().equals(employeeDetails.getEmail()) && 
            employeeRepo.existsByEmail(employeeDetails.getEmail())) {
            throw new RuntimeException("Employee with email " + employeeDetails.getEmail() + " already exists");
        }
        
        employee.setName(employeeDetails.getName());
        employee.setEmail(employeeDetails.getEmail());
        employee.setAge(employeeDetails.getAge());
        
        return employeeRepo.save(employee);
    }
    
    // Delete employee
    public void deleteEmployee(Long id) {
        Employee employee = employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        employeeRepo.delete(employee);
    }
    
    // Check if employee exists by id
    public boolean employeeExistsById(Long id) {
        return employeeRepo.existsById(id);
    }
    
    // Check if employee exists by email
    public boolean employeeExistsByEmail(String email) {
        return employeeRepo.existsByEmail(email);
    }
    
    // Get count of employees
    public long getEmployeeCount() {
        return employeeRepo.count();
    }
    
}