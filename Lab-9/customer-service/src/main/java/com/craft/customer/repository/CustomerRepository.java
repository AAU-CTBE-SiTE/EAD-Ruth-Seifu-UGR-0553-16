package com.craft.customer.repository;

import com.craft.customer.model.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface CustomerRepository extends MongoRepository<Customer, String> {

    Optional<Customer> findFirstByNameIgnoreCase(String name);
}
