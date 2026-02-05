package com.example.lazyloading;

import com.example.lazyloading.entity.Order;
import com.example.lazyloading.entity.User;
import com.example.lazyloading.repository.OrderRepository;
import com.example.lazyloading.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LazyLoadingExpApplication {

    public static void main(String[] args)
    {
        SpringApplication.run(LazyLoadingExpApplication.class, args);
    }

    @Bean
    CommandLineRunner run(UserRepository userRepo, OrderRepository orderRepo)
    {
        return args ->
        {
            User u1 = new User();
            u1.setName("Priyanka");
            userRepo.save(u1);

            Order o1 = new Order(null, "Mobile", 40000, u1);

            Order o2 = new Order(null, "USB", 2500, u1);

            orderRepo.save(o1);
            orderRepo.save(o2);
        };
    }

}
