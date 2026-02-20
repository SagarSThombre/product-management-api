package com.productapi.product_api.repository;

import com.productapi.product_api.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Integer> {
    List<Item> findByProduct_Id(Integer productId);
}