package com.example.databaseindex;

import com.example.databaseindex.entity.Customer;
import com.example.databaseindex.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DatabaseIndexExpApplication {

    public static void main(String[] args)
    {
        SpringApplication.run(DatabaseIndexExpApplication.class, args);
    }


    @Bean
    CommandLineRunner load(CustomerRepository repository)
    {
        return args ->
        {
            for(int i = 1; i <= 1000; i++)
            {
                Customer c = new  Customer(
                        null,
                    "User" + i,
                    "user" + i +" @gmail.com",
                    i % 2 == 0 ? "Pune" : "Mumbai",
                    i % 3 == 0 ? "ACTIVE" : "INACTIVE",
                    "user" + i
            );
                repository.save(c);
            }
        };
    }

}
