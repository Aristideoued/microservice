package com.microservice.orders.service;

import org.springframework.stereotype.Service;

import com.microservice.orders.communication.ProductClient;
import com.microservice.orders.communication.UserClient;
import com.microservice.orders.dto.OrderDetailsDto;
import com.microservice.orders.dto.ProductDto;
import com.microservice.orders.dto.UserDto;
import com.microservice.orders.model.Order;
import com.microservice.orders.model.OrderItem;
import com.microservice.orders.repository.OrderItemRepository;
import com.microservice.orders.repository.OrderRepository;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepo;
    private final OrderItemRepository itemRepo;

    private final UserClient userClient;
    private final ProductClient productClient;

    public OrderService(OrderRepository orderRepo,
            OrderItemRepository itemRepo,
            UserClient userClient,
            ProductClient productClient) {

        this.orderRepo = orderRepo;
        this.itemRepo = itemRepo;
        this.userClient = userClient;
        this.productClient = productClient;
    }

    public Order createOrder(Long userId, List<OrderItem> items) {

        Order order = new Order(userId, 0.0);
        order = orderRepo.save(order);

        for (OrderItem item : items) {
            item.setOrder(order);
            itemRepo.save(item);
        }

        // calcul total via service Products
        double total = items.stream()
                .map(item -> productClient.getProduct(item.getProductId()).price * item.getQuantity())
                .reduce(0.0, Double::sum);

        order.setTotal(total);
        return orderRepo.save(order);
    }

    public OrderDetailsDto getOrderDetails(Long id) {
        Order order = orderRepo.findById(id).orElseThrow();

        UserDto user = userClient.getUser(order.getUserId());

        List<ProductDto> products = order.getItems().stream()
                .map(i -> productClient.getProduct(i.getProductId()))
                .toList();

        return new OrderDetailsDto(order, user, products);
    }
}
