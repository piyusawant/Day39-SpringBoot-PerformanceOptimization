package com.example.lazyloading.dto;

public class UserOrderDTO
{
    private String userName;
    private String product;
    private double price;

    public UserOrderDTO(String userName, String product, double price)
    {
        this.userName = userName;
        this.product = product;
        this.price = price;
    }

    public String getUserName()
    {
        return userName;
    }
    public String getProduct() {
        return product;
    }

    public double getPrice() {
        return price;
    }
}
