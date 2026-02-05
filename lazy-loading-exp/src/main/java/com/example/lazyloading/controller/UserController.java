package com.example.lazyloading.controller;

import com.example.lazyloading.dto.UserOrderDTO;
import com.example.lazyloading.entity.User;
import com.example.lazyloading.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController
{
    private final UserRepository repository;

    public UserController(UserRepository repository)
    {
        this.repository = repository;
    }

    @GetMapping("/users")
    public List<User> getUsers()
    {
        return repository.findAllWithOrders();
    }

    @GetMapping("/user-orders")
    public List<UserOrderDTO> getUserOrders()
    {
        return repository.fetchUserOrders();
    }
}
