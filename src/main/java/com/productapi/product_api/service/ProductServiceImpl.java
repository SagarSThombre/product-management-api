package com.productapi.product_api.service;

import com.productapi.product_api.dto.ItemResponse;
import com.productapi.product_api.dto.ProductRequest;
import com.productapi.product_api.dto.ProductResponse;
import com.productapi.product_api.entity.Item;
import com.productapi.product_api.entity.Product;
import com.productapi.product_api.exception.ResourceNotFoundException;
import com.productapi.product_api.repository.ItemRepository;
import com.productapi.product_api.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.productapi.product_api.dto.ItemRequest;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;
    private final ItemRepository itemRepo;

    @Override
    public ProductResponse create(ProductRequest req) {
        Product p = new Product();
        p.setProductName(req.getProductName());
        p.setCreatedBy("ADMIN");
        p.setCreatedOn(LocalDateTime.now());
        repo.save(p);
        return map(p);
    }
    @Override
    public ItemResponse createItem(Integer productId, ItemRequest request) {

        Product product = repo.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        Item item = new Item();
        item.setProduct(product);
        item.setQuantity(request.getQuantity());

        Item saved = itemRepo.save(item);

        return mapItem(saved);
    }

    @Override
    public ProductResponse get(Integer id) {
        return map(repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found")));
    }

    @Override
    public Page<ProductResponse> getAll(Pageable pageable) {
        return repo.findAll(pageable).map(this::map);
    }

    @Override
    public ProductResponse update(Integer id, ProductRequest req) {
        Product p = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        p.setProductName(req.getProductName());
        p.setModifiedBy("ADMIN");
        p.setModifiedOn(LocalDateTime.now());

        repo.save(p);
        return map(p);
    }

    @Override
    public void delete(Integer id) {
        repo.deleteById(id);
    }

    @Override
    public List<ItemResponse> getItems(Integer productId) {
        // Return 404 if product doesn't exist
        repo.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        return itemRepo.findByProduct_Id(productId)
                .stream()
                .map(this::mapItem)
                .toList();
    }

    private ProductResponse map(Product p) {
        return ProductResponse.builder()
                .id(p.getId())
                .productName(p.getProductName())
                .createdBy(p.getCreatedBy())
                .createdOn(p.getCreatedOn())
                .build();
    }

    private ItemResponse mapItem(Item item) {
        return ItemResponse.builder()
                .id(item.getId())
                .productId(item.getProduct().getId())
                .quantity(item.getQuantity())
                .build();
    }
}