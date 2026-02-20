package com.productapi.product_api;

import com.productapi.product_api.dto.ProductRequest;
import com.productapi.product_api.dto.ProductResponse;
import com.productapi.product_api.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
@ActiveProfiles("test")
@SpringBootTest
class ProductServiceTest {

    @Autowired
    ProductService service;

    @Test
    void testCreate(){
        ProductRequest req=new ProductRequest();
        req.setProductName("Laptop");

        ProductResponse res=service.create(req);

        assertEquals("Laptop",res.getProductName());
    }
    @Test
    void contextLoads() {
        // just ensures application starts successfully

    }
}
