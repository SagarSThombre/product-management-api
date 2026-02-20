package com.productapi.product_api.controller;
import com.productapi.product_api.dto.ProductRequest;
import com.productapi.product_api.dto.ProductResponse;
import com.productapi.product_api.dto.ItemResponse;
import java.util.List;
import com.productapi.product_api.service.ProductService;
import jakarta.validation.Valid;
import lombok.*;
import com.productapi.product_api.dto.ItemRequest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.http.ResponseEntity;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @PostMapping
    public ResponseEntity<ProductResponse> create(
            @Valid @RequestBody ProductRequest req){
        return ResponseEntity.status(201).body(service.create(req));
    }

    @GetMapping("/{id}")
    public ProductResponse get(@PathVariable Integer id){
        return service.get(id);
    }

@GetMapping
public Page<ProductResponse> list(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size) {

    Pageable pageable = PageRequest.of(page, size);

    return service.getAll(pageable);
}
    @PostMapping("/{id}/items")
    public ResponseEntity<ItemResponse> createItem(
            @PathVariable Integer id,
            @Valid @RequestBody ItemRequest request
    ) {
        return ResponseEntity.status(201).body(service.createItem(id, request));
    }
    @GetMapping("/{id}/items")
    public List<ItemResponse> items(@PathVariable Integer id) {
        return service.getItems(id);
    }

    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable Integer id,
                                  @RequestBody ProductRequest req){
        return service.update(id,req);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id){
        service.delete(id);
        return ResponseEntity.ok("Deleted");
    }
}
