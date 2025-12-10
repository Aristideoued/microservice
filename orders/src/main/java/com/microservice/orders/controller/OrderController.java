package com.microservice.orders.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.microservice.orders.dto.OrderDetailsDto;
import com.microservice.orders.model.OrderItem;
import com.microservice.orders.service.OrderService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestParam Long userId, @RequestBody List<OrderItem> items) {
        var order = service.createOrder(userId, items);
        return ResponseEntity.created(URI.create("/api/orders/" + order.getId())).body(order);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDetailsDto> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getOrderDetails(id));
    }
}
