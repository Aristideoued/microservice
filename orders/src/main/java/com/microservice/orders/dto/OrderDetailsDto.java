package com.microservice.orders.dto;

import java.util.List;

import com.microservice.orders.model.Order;

public class OrderDetailsDto {

    public Order order;
    public UserDto user;
    public List<ProductDto> products;

    public OrderDetailsDto(Order order, UserDto user, List<ProductDto> products) {
        this.order = order;
        this.user = user;
        this.products = products;
    }
}
