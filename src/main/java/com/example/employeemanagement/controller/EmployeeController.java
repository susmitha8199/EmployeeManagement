package com.example.employeemanagement.controller;

import com.example.employeemanagement.dto.EmployeeWithDetails;
import com.example.employeemanagement.entity.EmployeeTable;
import com.example.employeemanagement.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Tag(name = "Employees", description = "Employee Management APIs")
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/with-details")
    public ResponseEntity<EmployeeTable> createEmployeeWithDetails(@RequestBody EmployeeWithDetails dto) {
        EmployeeTable employee = new EmployeeTable();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setCreatedBy(dto.getCreatedBy());
        employee.setCreatedOn(dto.getCreatedOn());

        employee.setAddress(dto.getAddress());
        employee.setCompany(dto.getCompany());

        EmployeeTable savedEmployee = employeeService.saveEmployeeWithDetails(employee, dto.getCompany(), dto.getAddress());
        return ResponseEntity.ok(savedEmployee);
    }

    @GetMapping("/with-details/{id}")
    public ResponseEntity<EmployeeTable> getEmployeeWithDetails(@PathVariable Long id) {
        EmployeeTable employee = employeeService.findById(id);
        if (employee == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(employee);
    }

    @GetMapping("/with-details")
    public List<EmployeeTable> getAllEmployeesWithDetails() {
        return employeeService.findAll();
    }

    @Operation(summary = "Create a new employee")
    @PostMapping
    public EmployeeTable createEmployee(@RequestBody EmployeeTable employeeTable) {
        return employeeService.save(employeeTable);
    }

    @Operation(summary = "Get an employee by id")
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeTable> getEmployee(@PathVariable Long id) {
        logger.info("Fetching employee by ID: {}", id);
        EmployeeTable employeeTable = employeeService.findById(id);
        if (employeeTable == null) {
            logger.warn("Employee not found with ID: {}", id);
            return ResponseEntity.notFound().build();
        }
        logger.info("Employee found: {}", employeeTable);
        return ResponseEntity.ok(employeeTable);
    }

    @Operation(summary = "Search employees by name")
    @GetMapping("/search")
    public List<EmployeeTable> getByName(@RequestParam String name) {
        return employeeService.findByName(name);
    }

    @Operation(summary = "Get all employees")
    @GetMapping
    public List<EmployeeTable> getAllEmployees() {
        return employeeService.findAll();
    }

    @Operation(summary = "Update an existing employee")
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeTable> updateEmployee(@PathVariable Long id, @RequestBody EmployeeTable updatedEmployee) {
        EmployeeTable employeeTable = employeeService.findById(id);
        if (employeeTable == null) {
            return ResponseEntity.notFound().build();
        }

        employeeTable.setName(updatedEmployee.getName());
        employeeTable.setEmail(updatedEmployee.getEmail());
        employeeTable.setPhone(updatedEmployee.getPhone());
        employeeTable.setCreatedBy(updatedEmployee.getCreatedBy());
        employeeTable.setCreatedOn(updatedEmployee.getCreatedOn());

        EmployeeTable savedEmployee = employeeService.save(employeeTable);
        return ResponseEntity.ok(savedEmployee);
    }

    @Operation(summary = "Delete an employee by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}