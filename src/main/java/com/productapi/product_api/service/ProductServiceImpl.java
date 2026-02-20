package com.productapi.product_api.service;
import com.productapi.product_api.dto.ProductRequest;
import com.productapi.product_api.dto.ProductResponse;
import com.productapi.product_api.entity.Product;
import com.productapi.product_api.exception.ResourceNotFoundException;
import com.productapi.product_api.repository.ProductRepository;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.productapi.product_api.dto.ProductRequest;
import com.productapi.product_api.dto.ProductResponse;
import org.springframework.data.domain.Page;
import java.time.LocalDateTime;
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    public ProductResponse create(ProductRequest req){
        Product p=new Product();
        p.setProductName(req.getProductName());
        p.setCreatedBy("ADMIN");
        p.setCreatedOn(LocalDateTime.now());
        repo.save(p);
        return map(p);
    }

    public ProductResponse get(Integer id){
        return map(repo.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Not found")));
    }

    public Page<ProductResponse> getAll(Pageable pageable){
        return repo.findAll(pageable).map(this::map);
    }

    public ProductResponse update(Integer id,ProductRequest req){
        Product p=repo.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Not found"));

        p.setProductName(req.getProductName());
        p.setModifiedBy("ADMIN");
        p.setModifiedOn(LocalDateTime.now());

        repo.save(p);
        return map(p);
    }

    public void delete(Integer id){
        repo.deleteById(id);
    }

    private ProductResponse map(Product p){
        return ProductResponse.builder()
                .id(p.getId())
                .productName(p.getProductName())
                .createdBy(p.getCreatedBy())
                .createdOn(p.getCreatedOn())
                .build();
    }
}
