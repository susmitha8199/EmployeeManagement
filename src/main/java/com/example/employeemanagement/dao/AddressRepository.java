package com.example.employeemanagement.dao;

import com.example.employeemanagement.entity.Address;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AddressRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public Address save(Address address) {
        if (address.getId() == null) {
            entityManager.persist(address);
            return address;
        } else {
            return entityManager.merge(address);
        }
    }

    public Address findById(Long id) {
        return entityManager.find(Address.class, id);
    }

    public List<Address> findByCity(String city) {
        TypedQuery<Address> query = entityManager.createQuery(
                "SELECT a FROM Address a WHERE a.city = :city", Address.class);
        query.setParameter("city", city);
        return query.getResultList();
    }

    public List<Address> findByState(String state) {
        TypedQuery<Address> query = entityManager.createQuery(
                "SELECT a FROM Address a WHERE a.state = :state", Address.class);
        query.setParameter("state", state);
        return query.getResultList();
    }

    public List<Address> findByZip(String zip) {
        TypedQuery<Address> query = entityManager.createQuery(
                "SELECT a FROM Address a WHERE a.zip = :zip", Address.class);
        query.setParameter("zip", zip);
        return query.getResultList();
    }

    public List<Address> findAll() {
        return entityManager.createQuery("SELECT a FROM Address a", Address.class)
                .getResultList();
    }

    public void deleteById(Long id) {
        Address address = findById(id);
        if (address != null) {
            entityManager.remove(address);
        }
    }
}