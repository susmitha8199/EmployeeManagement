package com.example.employeemanagement.controller;

import com.example.employeemanagement.entity.Company;
import com.example.employeemanagement.service.CompanyService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/company")
public class CompanyController {
    private final CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @PostMapping
    public Company createCompany(@Valid @RequestBody Company company) {
        return companyService.save(company);
    }

    @GetMapping
    public List<Company> getCompanyDetails() {
        return companyService.findAll();
    }

    @GetMapping("/{id}")
    public Company getById(@PathVariable Long id) {
        return companyService.findById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Company> updateCompany(@PathVariable Long id, @Valid @RequestBody Company updatedCompany) {
        Company company = companyService.findById(id);
        if (company == null) {
            return ResponseEntity.notFound().build();
        }
        company.setName(updatedCompany.getName());

        Company savedCompany = companyService.save(company);
        return ResponseEntity.ok(savedCompany);
    }
}
