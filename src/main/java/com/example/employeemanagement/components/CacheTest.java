package com.example.employeemanagement.components;

import com.example.employeemanagement.entity.EmployeeTable;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class CacheTest implements CommandLineRunner {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public void run(String... args) {
        // Insert employee if not already present
        EmployeeTable existing = entityManager.find(EmployeeTable.class, 1L);
        if (existing == null) {
            System.out.println("No employee found with ID. Inserting test record.");
            EmployeeTable newEmp = new EmployeeTable(
                    "test cache",
                    "testcache@example.com",
                    "1234567890",
                    "admin",
                    LocalDateTime.now()
            );
            entityManager.persist(newEmp);
            entityManager.flush(); // Ensure it's written to DB
            System.out.println("Inserted employee with ID = " + newEmp.getId());
        }
        System.out.println("Fetching employee with ID (First time) --> should hit DB");
        EmployeeTable emp1 = entityManager.find(EmployeeTable.class, 1L);
        System.out.println(emp1);

        System.out.println("Fetching employee with ID (Second time) --> should hit cache");
        EmployeeTable emp2 = entityManager.find(EmployeeTable.class, 1L);
        System.out.println(emp2);
    }
}