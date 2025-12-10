package com.microservice.orders.communication;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.microservice.orders.dto.ProductDto;

import java.util.List;

@Service
public class ProductClient {

    private final RestTemplate rest;

    public ProductClient() {
        this.rest = new RestTemplate();
    }

    public ProductDto getProduct(Long id) {
        return rest.getForObject(
                "http://products:8002/api/products/" + id,
                ProductDto.class);
    }

    public List<ProductDto> getProducts(List<Long> ids) {
        return ids.stream()
                .map(this::getProduct)
                .toList();
    }
}
