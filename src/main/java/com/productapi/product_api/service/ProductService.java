package com.productapi.product_api.service;

import com.productapi.product_api.dto.ProductRequest;
import com.productapi.product_api.dto.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import com.productapi.product_api.dto.ItemRequest;
import com.productapi.product_api.dto.ItemResponse;

public interface ProductService {

    ProductResponse create(ProductRequest req);
    ProductResponse get(Integer id);
    Page<ProductResponse> getAll(Pageable pageable);
    ProductResponse update(Integer id,ProductRequest req);
    void delete(Integer id);
    List<ItemResponse> getItems(Integer productId);
    ItemResponse createItem(Integer productId, ItemRequest request);
}
