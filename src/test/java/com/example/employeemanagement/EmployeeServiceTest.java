package com.example.employeemanagement;

import com.example.employeemanagement.dao.CompanyRepository;
import com.example.employeemanagement.dao.EmployeeRepository;
import com.example.employeemanagement.entity.EmployeeTable;
import com.example.employeemanagement.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;

public class EmployeeServiceTest {
    private EmployeeRepository employeeRepository;
    private CompanyRepository companyRepository;
    private EmployeeService employeeService;

    @BeforeEach
    void setUp() {
        employeeRepository = mock(EmployeeRepository.class);
        employeeService = new EmployeeService(employeeRepository, companyRepository);
    }

    @Test
    @DisplayName("Save employee")
    void testSave() {
        EmployeeTable employee = new EmployeeTable();
        employee.setName("susmitha");

        when(employeeRepository.save(employee)).thenReturn(employee);

        EmployeeTable saved = employeeService.save(employee);
        assertThat(saved.getName()).isEqualTo("susmitha");

        verify(employeeRepository, times(1)).save(employee);
    }

    @Test
    @DisplayName("Find employee by ID")
    void testFindById() {
        EmployeeTable employee = new EmployeeTable();
        employee.setId(1L);
        employee.setName("susmitha");

        when(employeeRepository.findById(1L)).thenReturn(employee);

        EmployeeTable found = employeeService.findById(1L);
        assertThat(found.getId()).isEqualTo(1L);
        assertThat(found.getName()).isEqualTo("susmitha");

        verify(employeeRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Find employees by name")
    void testFindByName() {
        EmployeeTable e1 = new EmployeeTable();
        e1.setName("susmitha");

        when(employeeRepository.findByName("susmitha")).thenReturn(List.of(e1));

        List<EmployeeTable> result = employeeService.findByName("susmitha");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("susmitha");

        verify(employeeRepository, times(1)).findByName("susmitha");
    }

    @Test
    @DisplayName("Find all employees")
    void testFindAll() {
        EmployeeTable e1 = new EmployeeTable();
        EmployeeTable e2 = new EmployeeTable();
        when(employeeRepository.findAll()).thenReturn(Arrays.asList(e1, e2));

        List<EmployeeTable> employees = employeeService.findAll();
        assertThat(employees).hasSize(2);

        verify(employeeRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Delete employee by ID")
    void testDeleteById() {
        doNothing().when(employeeRepository).deleteById(1L);

        employeeService.deleteById(1L);
        verify(employeeRepository, times(1)).deleteById(1L);
    }
}
