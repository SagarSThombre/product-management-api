package com.productapi.product_api.entity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
@Table(indexes = {
        @Index(name="idx_product_name",columnList="productName")
})

@Entity
@Getter
@Setter
@NoArgsConstructor @AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable=false)
    private String productName;

    private String createdBy;
    private LocalDateTime createdOn;
    private String modifiedBy;
    private LocalDateTime modifiedOn;
}
