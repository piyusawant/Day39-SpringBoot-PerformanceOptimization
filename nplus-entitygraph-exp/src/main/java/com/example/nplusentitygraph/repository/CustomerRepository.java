package com.example.nplusentitygraph.repository;

import com.example.nplusentitygraph.entity.Customer;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long>
{
    //Normal Lazy Loading (will cause N+1)
    List<Customer> findAll();

    //Using EntityGraph
    @EntityGraph(attributePaths = "addresses")
    @Query("SELECT c FROM Customer c")
    List<Customer> findAllWithAddresses();

    //Using Fetch Join
    @Query("SELECT c FROM Customer c JOIN FETCH c.addresses")
    List<Customer> fetchJoinCustomers();

}
