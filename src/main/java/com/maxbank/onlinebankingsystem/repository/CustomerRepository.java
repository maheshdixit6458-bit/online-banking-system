package com.maxbank.onlinebankingsystem.repository;

import com.maxbank.onlinebankingsystem.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository
        extends JpaRepository<Customer,Long> {
    boolean existsByEmail(String email);
}
/*
Spring Data JPA generates the implementation for you.
- save(customer) saves a customer.
        - findById(id) retrieves a customer by ID.
        - findAll() retrieves all customers.
        - existsByEmail(email) checks whether an email is already registered.

 */
