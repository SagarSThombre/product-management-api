package com.productapi.product_api.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
public class ProductRequest {

    @NotBlank(message="Name required")
    private String productName;
}
