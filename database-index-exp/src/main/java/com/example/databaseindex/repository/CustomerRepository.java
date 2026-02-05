package com.example.databaseindex.repository;

import com.example.databaseindex.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long>
{
    List<Customer> findByEmail(String email);

    List<Customer> findByCityAndStatus(String city, String status);

    Customer findByUsername(String username);

}
