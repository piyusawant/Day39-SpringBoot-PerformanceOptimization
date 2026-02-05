package com.example.queryoptimization.dto;

public class OrderDTO
{
    private Long id;
    private String product;
    private double price;

    public OrderDTO(Long id, String product, double price)
    {
        this.id = id;
        this.product = product;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public String getProduct() {
        return product;
    }

    public double getPrice() {
        return price;
    }
}
