package com.example.employeemanagement.dao;

import com.example.employeemanagement.entity.Company;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CompanyRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public Company save(Company company) {
        if (company.getId() == null) {
            entityManager.persist(company);
            return company;
        } else {
            return entityManager.merge(company);
        }
    }

    public Company findById(Long id) {
        return entityManager.find(Company.class, id);
    }

    public List<Company> findAll() {
        return entityManager.createQuery("SELECT c FROM Company c", Company.class)
                .getResultList();
    }

    public Company findByName(String name) {
        return entityManager.find(Company.class, name);
    }

    public void deleteById(Long id) {
        Company company = findById(id);
        if (company != null) {
            entityManager.remove(company);
        }
    }
}