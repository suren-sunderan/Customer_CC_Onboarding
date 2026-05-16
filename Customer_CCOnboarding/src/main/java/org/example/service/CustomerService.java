package org.example.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.example.entity.Customer;
import org.example.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // retrieves all customers from database
    @Transactional(readOnly = true)
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    // retrieves customers with pagination using pageable which supports for page, size, sort
    @Transactional(readOnly = true)
    public Page<Customer> getAllCustomersPaginated(Pageable pageable) {
        return customerRepository.findAll(pageable);
    }

    // retrieves customer by ID from database
    @Transactional(readOnly = true)
    public Customer getCustomerById(String customerId) {
        return customerRepository.findById(customerId).orElse(null);
    }

    // takes customer object and uses jpa repository save() method to create a record/update a record if ID already exists
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    // deletes customer by ID from database
    public void deleteCustomer(String customerId) {
        customerRepository.deleteById(customerId);
    }
}
