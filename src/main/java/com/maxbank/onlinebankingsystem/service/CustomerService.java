package com.maxbank.onlinebankingsystem.service;

import com.maxbank.onlinebankingsystem.dto.CustomerRegistrationRequest;
import com.maxbank.onlinebankingsystem.entity.Customer;
import com.maxbank.onlinebankingsystem.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    @Transactional
    public Customer registerCustomer(CustomerRegistrationRequest request){
        String email = request.email().trim().toLowerCase();
        if(customerRepository.existsByEmail(email)){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email is already registered"
            );
        }
        // Continue with customer registration logic
        Customer customer = new Customer();
        customer.setFullName(request.fullName().trim());
        customer.setEmail(email);
        customer.setPhone(request.phone());

        return customerRepository.save(customer);
    }
    @Transactional
    public Customer getCustomerById(Long id){
        return customerRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer not found with id: " + id
                ));
    }
}
