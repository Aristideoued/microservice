package com.microservice.orders.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.microservice.orders.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
