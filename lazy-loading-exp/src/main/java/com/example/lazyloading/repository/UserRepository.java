package com.example.lazyloading.repository;

import com.example.lazyloading.dto.UserOrderDTO;
import com.example.lazyloading.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long>
{
    @Query("SELECT u FROM User u JOIN FETCH u.orders")
    List<User>findAllWithOrders();

    @Query("SELECT new com.example.lazyloading.dto.UserOrderDTO(u.name, o.product, o.price)"
    + "FROM User u JOIN u.orders o")
    List<UserOrderDTO> fetchUserOrders();

}
