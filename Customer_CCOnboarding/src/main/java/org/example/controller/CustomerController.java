package org.example.controller;

import org.example.entity.Customer;
import org.example.service.CustomerService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;


// CustomerController for handling customer related requests such as customer onboarding, customer retrieval, customer update, customer delete
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    // typical page 0 and size 20 if it is empty
    public Page<Customer> getAllCustomers(Pageable pageable) {
        return customerService.getAllCustomersPaginated(pageable);
    }

    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerService.createCustomer(customer);
    }

    @GetMapping("/{customerId}")
    public Customer getCustomerById(@PathVariable String customerId) {
        return customerService.getCustomerById(customerId);
    }
}
