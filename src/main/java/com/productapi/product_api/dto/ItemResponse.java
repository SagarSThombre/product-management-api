package com.productapi.product_api.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ItemResponse {
    private Integer id;
    private Integer productId;
    private Integer quantity;
}