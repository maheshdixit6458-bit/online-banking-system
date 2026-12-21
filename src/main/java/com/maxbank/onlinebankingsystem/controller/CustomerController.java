package com.maxbank.onlinebankingsystem.controller;

import com.maxbank.onlinebankingsystem.dto.CustomerRegistrationRequest;
import com.maxbank.onlinebankingsystem.entity.Customer;
import com.maxbank.onlinebankingsystem.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService){
        this.customerService = customerService;
    }
    @PostMapping
    public ResponseEntity<Customer> registerCustomer(
            @Valid @RequestBody CustomerRegistrationRequest request){
        Customer customer = customerService.registerCustomer(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(customer);
    }
    public ResponseEntity<Customer> getCustomerById(
            @PathVariable Long id){
        return ResponseEntity.ok(
                customerService.getCustomerById(id)
        );
    }

}
