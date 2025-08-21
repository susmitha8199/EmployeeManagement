package com.example.employeemanagement.controller;

import com.example.employeemanagement.entity.Address;
import com.example.employeemanagement.entity.EmployeeTable;
import com.example.employeemanagement.service.AddressService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/addresses")
public class AddressController {
    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    // Create a new Address with validation
    @PostMapping
    public ResponseEntity<Address> createAddress(@Valid @RequestBody Address address) {
        Address saved = addressService.save(address);
        System.out.println("Validating address: " + saved);
        return ResponseEntity.ok(saved);
    }

    // Get all addresses
    @GetMapping
    public List<Address> getAllAddresses() {
        return addressService.findAll();
    }

    // Get address by ID
    @GetMapping("/{id}")
    public ResponseEntity<Address> getAddressById(@PathVariable Long id) {
        return addressService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update address by ID with validation
    @PutMapping("/{id}")
    public ResponseEntity<Address> updateAddress(@PathVariable Long id, @Valid @RequestBody Address addressDetails) {
        return addressService.findById(id).map(existing  -> {
            addressDetails.setId(id); // preserve original ID
            Address updated = addressService.save(addressDetails);
            return ResponseEntity.ok(updated);
        }).orElse(ResponseEntity.notFound().build());
    }

    // Delete address by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAddress(@PathVariable Long id) {
        addressService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}