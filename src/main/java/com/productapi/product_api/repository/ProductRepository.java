package com.productapi.product_api.repository;
import com.productapi.product_api.entity.Product;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Integer> {}

