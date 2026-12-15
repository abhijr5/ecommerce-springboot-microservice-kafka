package com.javahub.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.javahub.entity.ProductCategory;
import com.javahub.entity.ProductStatus;

import lombok.Data;

@Data
public class ProductResponse {

    private Long id;

    private String productName;

    private String sku;

    private String description;

    private BigDecimal price;

    private Integer quantity;

    private ProductCategory category;

    private ProductStatus status;

    private String imageUrl;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}