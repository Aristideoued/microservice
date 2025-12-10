package com.microservice.orders.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.microservice.orders.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
