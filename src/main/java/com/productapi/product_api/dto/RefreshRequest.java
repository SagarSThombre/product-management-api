package com.productapi.product_api.dto;

import lombok.Data;

@Data
public class RefreshRequest {
    private String refreshToken;
}