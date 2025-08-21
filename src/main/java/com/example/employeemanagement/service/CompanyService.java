package com.example.employeemanagement.service;

import com.example.employeemanagement.dao.CompanyRepository;
import com.example.employeemanagement.entity.Company;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service

public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Transactional(rollbackFor = Exception.class)
    public Company save(Company company) {
        Company saved = companyRepository.save(company);
        // Simulate failure (e.g. invalid  name)
        if (company.getName() != null && company.getName().equalsIgnoreCase("invalid")) {
            throw new RuntimeException("Invalid name — triggering rollback.");
        }
        return saved;
    }

    public Company findById(Long id) {
        return companyRepository.findById(id);
    }

    public Company findByName(String name) {
        return companyRepository.findByName(name);
    }

    public List<Company> findAll() {
        return companyRepository.findAll();
    }

    public void deleteById(Long id) {
        companyRepository.deleteById(id);
    }
}
