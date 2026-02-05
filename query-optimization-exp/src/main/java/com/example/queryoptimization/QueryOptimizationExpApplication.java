package com.example.queryoptimization;

import com.example.queryoptimization.entity.OrderEntity;
import com.example.queryoptimization.repository.OrderRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class QueryOptimizationExpApplication {

    public static void main(String[] args)
    {
        SpringApplication.run(QueryOptimizationExpApplication.class, args);
    }

    @Bean
    CommandLineRunner load(OrderRepository repository)
    {
        return args ->
        {
           for(int i = 1; i<= 1000; i++)
           {
               repository.save(new OrderEntity(null, "Product" + i,
                       i % 2 == 0 ? "Electronics" : "Books",
                       i % 3 == 0 ? "DELIEVERED" : "PENDING",
                       i * 10,
                       "Customer" + i,
                       "user" + i + "@mail.com"
               ));
           }
        };
    }

}
