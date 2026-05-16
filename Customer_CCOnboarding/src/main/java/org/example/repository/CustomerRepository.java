package org.example.repository;

import org.example.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// jpa repository has ready to use method such as save(), findById(), findAll(), delete(
public interface CustomerRepository extends JpaRepository<Customer, String> {

}
