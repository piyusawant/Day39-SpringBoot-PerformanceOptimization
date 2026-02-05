package com.example.lazyloading.repository;

import com.example.lazyloading.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
