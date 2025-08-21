package com.example.employeemanagement.service;

import com.example.employeemanagement.dao.EmployeeRepository;
import com.example.employeemanagement.dao.CompanyRepository;
import com.example.employeemanagement.entity.EmployeeTable;
import com.example.employeemanagement.entity.Address;
import com.example.employeemanagement.entity.Company;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final CompanyRepository companyRepository;

    public EmployeeService(EmployeeRepository employeeRepository, CompanyRepository companyRepository) {
        this.employeeRepository = employeeRepository;
        this.companyRepository = companyRepository;
    }

    public EmployeeTable save(EmployeeTable employeeTable) {
        return employeeRepository.save(employeeTable);
    }

    public EmployeeTable findById(Long id) {
        return employeeRepository.findById(id);
    }

    public List<EmployeeTable> findByName(String name) {
        return employeeRepository.findByName(name);
    }

    public List<EmployeeTable> findAll() {
        return employeeRepository.findAll();
    }

    public void deleteById(Long id) {
        employeeRepository.deleteById(id);
    }

    public EmployeeTable saveEmployeeWithDetails(EmployeeTable employee, Company company, Address address) {
        if (company != null) {
            if (company.getId() != null) {
                // Fetch managed company from DB
                Company existingCompany = companyRepository.findById(company.getId());
                if (existingCompany != null) {
                    employee.setCompany(existingCompany);
                } else {
                    // If company with id not found, save new one
                    employee.setCompany(companyRepository.save(company));
                }
            } else {
                // New company, save it first
                employee.setCompany(companyRepository.save(company));
            }
        }

        // Set address (will be cascaded if cascade=ALL)
        employee.setAddress(address);

        return employeeRepository.save(employee);
    }
}
