package com.example.employeemanagement.service;

import com.example.employeemanagement.dao.AddressRepository;
import com.example.employeemanagement.entity.Address;
import com.example.employeemanagement.entity.EmployeeTable;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AddressService {

    private final AddressRepository addressRepository;

    public AddressService(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    // Save or update an Address
    public Address save(Address address) {
        return addressRepository.save(address);
    }

    // Find address by ID
    public Optional<Address> findById(Long id) {
        Address address = addressRepository.findById(id);
        return Optional.ofNullable(address);
    }

    // Find all addresses by city
    public List<Address> findByCity(String city) {
        return addressRepository.findByCity(city);
    }

    // Find all addresses by state
    public List<Address> findByState(String state) {
        return addressRepository.findByState(state);
    }

    // Find all addresses by zip code
    public List<Address> findByZip(String zip) {
        return addressRepository.findByZip(zip);
    }

    // Find all
    public List<Address> findAll() {
        return addressRepository.findAll();
    }

    // Delete by id
    public void deleteById(Long id) {
        addressRepository.deleteById(id);
    }
}
