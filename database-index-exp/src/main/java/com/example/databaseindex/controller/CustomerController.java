package com.example.databaseindex.controller;

import com.example.databaseindex.entity.Customer;
import com.example.databaseindex.repository.CustomerRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CustomerController
{
    private final CustomerRepository repository;

    public CustomerController(CustomerRepository repository)
    {
        this.repository = repository;
    }

    @GetMapping("/email")
    public List<Customer> findByEmail(@RequestParam String email)
    {
        long start = System.currentTimeMillis();
        List<Customer> list = repository.findByEmail(email);
        Long end = System.currentTimeMillis();

        System.out.println("Time Taken: " + (end - start) + "ms");
        return list;
    }

    @GetMapping("/city-status")
    public List<Customer> findByCityStatus(@RequestParam String city, @RequestParam String status)
    {
       return repository.findByCityAndStatus(city, status);
    }

    @GetMapping("/username")
    public Customer findByUsername(@RequestParam String username)
    {
        return repository.findByUsername(username);
    }

}
