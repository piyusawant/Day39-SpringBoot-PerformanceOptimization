package com.example.nplusentitygraph;

import com.example.nplusentitygraph.entity.Address;
import com.example.nplusentitygraph.entity.Customer;
import com.example.nplusentitygraph.repository.AddressRepository;
import com.example.nplusentitygraph.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class NplusEntitygraphExpApplication {

    public static void main(String[] args)
    {
        SpringApplication.run(NplusEntitygraphExpApplication.class, args);
    }


    @Bean
    CommandLineRunner run(CustomerRepository customerRepo, AddressRepository addressRepo)
    {
        return args ->
        {
            Customer c1 = new Customer();
            c1.setName("Priyanka");
            customerRepo.save(c1);

            Customer c2 = new Customer();
            c2.setName("Rohan");
            customerRepo.save(c2);

            Address a1 = new Address(null, "Pune", "MH", c1);
            Address a2 = new Address(null, "Delhi", "DL", c2);
            Address a3 = new Address(null, "Mumbai", "MH", c2);

            addressRepo.save(a1);
            addressRepo.save(a2);
            addressRepo.save(a3);

        };
    }

}
