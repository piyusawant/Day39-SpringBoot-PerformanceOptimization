package com.example.queryoptimization.repository;

import com.example.queryoptimization.dto.OrderDTO;
import com.example.queryoptimization.entity.OrderEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderRepository extends JpaRepository<OrderEntity, Long>
{
    //Projection(only required Columns)
    @Query("SELECT new com.example.queryoptimization.dto.OrderDTO(o.id, o.product, o.price)" +
    "FROM OrderEntity o WHERE o.status = :status")
    List<OrderDTO> optimizedFindByStatus(String status);

    Page<OrderEntity> findByCategory(String category, Pageable pageable);

}
