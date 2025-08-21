package com.example.employeemanagement;

import com.example.employeemanagement.dao.EmployeeRepository;
import com.example.employeemanagement.entity.EmployeeTable;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional

public class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Test
    @DisplayName("Save and find employee by ID")
    void testSaveAndFindById() {
        EmployeeTable employee = new EmployeeTable();
        employee.setName("susmitha");
        employee.setEmail("susmitha@example.com");
        employee.setPhone("1234567890");
        employee.setCreatedBy("admin");
        employee.setCreatedOn(LocalDateTime.now());

        EmployeeTable saved = employeeRepository.save(employee);
        EmployeeTable found = employeeRepository.findById(saved.getId());

        assertThat(found).isNotNull();
        assertThat(found.getName()).isEqualTo("susmitha");
    }

    @Test
    @DisplayName("Find by name")
    void testFindByName() {
        EmployeeTable employee = new EmployeeTable();
        employee.setName("madhuri");
        employee.setEmail("madhuri@example.com");
        employee.setPhone("123");
        employee.setCreatedBy("admin");
        employee.setCreatedOn(LocalDateTime.now());

        employeeRepository.save(employee);
        List<EmployeeTable> results = employeeRepository.findByName("madhuri");

        assertThat(results).isNotEmpty();
        assertThat(results.get(0).getName()).isEqualTo("madhuri");
    }

    @Test
    @DisplayName("Delete employee")
    void testDeleteById() {
        EmployeeTable employee = new EmployeeTable();
        employee.setName("kushal");
        employee.setEmail("kushal@example.com");
        employee.setPhone("987");
        employee.setCreatedBy("admin");
        employee.setCreatedOn(LocalDateTime.now());

        EmployeeTable saved = employeeRepository.save(employee);
        Long id = saved.getId();

        employeeRepository.deleteById(id);
        EmployeeTable deleted = employeeRepository.findById(id);

        assertThat(deleted).isNull();
    }

}


