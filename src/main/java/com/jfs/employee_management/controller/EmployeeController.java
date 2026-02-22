package com.jfs.employee_management.controller;


import com.jfs.employee_management.model.Employee;
import com.jfs.employee_management.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    // 1. CREATE
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeRepository.save(employee);
    }

    // 2. READ - Display All
    @GetMapping("/displayAll")
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // 3. READ - Display By ID
    @GetMapping("/display/{employeeId}")
    public Employee getEmployeeById(@PathVariable String employeeId) {
        return employeeRepository.findById(employeeId).orElse(null);
    }

    // 4. UPDATE
    @PutMapping("/update/{employeeId}")
    public Employee updateEmployee(@PathVariable String employeeId,
                                   @RequestBody Employee updatedEmployee) {

        Optional<Employee> optionalEmployee = employeeRepository.findById(employeeId);

        if (optionalEmployee.isPresent()) {
            Employee employee = optionalEmployee.get();
            employee.setEmployeeName(updatedEmployee.getEmployeeName());
            employee.setEmployeeEmail(updatedEmployee.getEmployeeEmail());
            employee.setLocation(updatedEmployee.getLocation());

            return employeeRepository.save(employee);
        } else {
            return null;
        }
    }

    // 5. DELETE
    @DeleteMapping("/delete/{employeeId}")
    public String deleteEmployee(@PathVariable String employeeId) {

        if (employeeRepository.existsById(employeeId)) {
            employeeRepository.deleteById(employeeId);
            return "Employee deleted successfully";
        } else {
            return "Employee not found";
        }
    }
}