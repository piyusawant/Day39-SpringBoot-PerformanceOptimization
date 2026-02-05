package com.example.queryoptimization.controller;

import com.example.queryoptimization.dto.OrderDTO;
import com.example.queryoptimization.entity.OrderEntity;
import com.example.queryoptimization.repository.OrderRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class OrderController
{
    private final OrderRepository repository;

    public OrderController(OrderRepository repository)
    {
        this.repository = repository;
    }

    //Optimized using DTO
    @GetMapping("/fast-orders")
    public List<OrderDTO> fast(@RequestParam("status") String status)
    {
        return repository.optimizedFindByStatus(status);
    }

    //Pagination
    @GetMapping("/paged-orders")
    public Page<OrderEntity> paged(@RequestParam String category,
                                   @RequestParam int page,
                                   @RequestParam int size)
    {
        return repository.findByCategory(category, PageRequest.of(page, size));
    }

}







