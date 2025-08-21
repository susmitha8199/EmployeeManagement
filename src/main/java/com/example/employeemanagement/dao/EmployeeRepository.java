package com.example.employeemanagement.dao;

import com.example.employeemanagement.entity.EmployeeTable;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class EmployeeRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public EmployeeTable save(EmployeeTable employee) {
        if (employee.getId() == null) {
            entityManager.persist(employee);
            return employee;
        } else {
            return entityManager.merge(employee);
        }
    }

    public EmployeeTable findById(Long id) {
        return entityManager.find(EmployeeTable.class, id);
    }

    public List<EmployeeTable> findByName(String name) {
        return entityManager.createQuery(
                        "SELECT e FROM EmployeeTable e WHERE e.name = :name", EmployeeTable.class)
                .setParameter("name", name)
                .getResultList();
    }

    public List<EmployeeTable> findAll() {
        return entityManager.createQuery("SELECT e FROM EmployeeTable e", EmployeeTable.class)
                .getResultList();
    }

    public void deleteById(Long id) {
        EmployeeTable employee = findById(id);
        if (employee != null) {
            entityManager.remove(employee);
        }
    }
}