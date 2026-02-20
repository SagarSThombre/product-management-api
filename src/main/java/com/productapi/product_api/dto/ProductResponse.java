package com.productapi.product_api.dto;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
@Data
@Builder
public class ProductResponse {
    private Integer id;
    private String productName;
    private String createdBy;
    private LocalDateTime createdOn;
}
