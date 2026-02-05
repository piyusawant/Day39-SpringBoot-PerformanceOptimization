package com.example.nplusentitygraph.controller;

import com.example.nplusentitygraph.entity.Customer;
import com.example.nplusentitygraph.repository.CustomerRepository;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class CustomerController
{
    private final CustomerRepository repository;

    public CustomerController(CustomerRepository repository)
    {
        this.repository = repository;
    }

    //N + 1 problem
    @GetMapping("/customers")
    public List<Customer> getCustomer()
    {
        return repository.findAll();
    }

    //EntityGraph fix
    @GetMapping("/customers-entitygraph")
    public List<Customer> getCustomerEG()
    {
        return repository.findAllWithAddresses();
    }

    //FEtch Join fix
    @GetMapping("/customers-fetch")
    public List<Customer> getyCustomerFetch()
    {
        return repository.fetchJoinCustomers();
    }

}
