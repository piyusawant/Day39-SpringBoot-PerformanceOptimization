package com.example.queryoptimization.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderEntity
{
    @Id
    @GeneratedValue
    private Long id;

    private String product;
    private String category;
    private String status;
    private double price;
    private String customerName;
    private String email;

}
