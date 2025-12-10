package com.microservice.products.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.microservice.products.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
