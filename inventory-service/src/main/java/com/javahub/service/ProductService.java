package com.javahub.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.javahub.dto.ProductRequest;
import com.javahub.entity.Product;
import com.javahub.entity.ProductCategory;
import com.javahub.entity.ProductStatus;
import com.javahub.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product createProduct(ProductRequest request) {
        if (productRepository.existsBySku(request.getSku())) {
            throw new RuntimeException("Product SKU already exists");
        }

        Product product = new Product();
        applyRequest(product, request);
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found: " + id));
    }

    public List<Product> getProductsByCategory(ProductCategory category) {
        return productRepository.findByCategory(category);
    }

    public Product updateProduct(Long id, ProductRequest request) {
        Product product = getProductById(id);

        if (!product.getSku().equals(request.getSku())
                && productRepository.existsBySku(request.getSku())) {
            throw new RuntimeException("Product SKU already exists");
        }

        applyRequest(product, request);
        return productRepository.save(product);
    }

    public Product updateStock(Long id, Integer quantity) {
        if (quantity < 0) {
            throw new RuntimeException("Stock cannot be negative");
        }

        Product product = getProductById(id);
        product.setQuantity(quantity);
        product.setStatus(quantity == 0 ? ProductStatus.OUT_OF_STOCK : ProductStatus.AVAILABLE);
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        productRepository.delete(getProductById(id));
    }

    private void applyRequest(Product product, ProductRequest request) {
        product.setProductName(request.getProductName());
        product.setSku(request.getSku());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setCategory(parseCategory(request.getCategory()));
        product.setImageUrl(request.getImageUrl());

        if (request.getQuantity() != null && request.getQuantity() == 0) {
            product.setStatus(ProductStatus.OUT_OF_STOCK);
        } else {
            product.setStatus(parseStatus(request.getStatus()));
        }
    }

    private ProductCategory parseCategory(String value) {
        if (value == null || value.isBlank()) {
            return ProductCategory.OTHER;
        }
        try {
            return ProductCategory.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            return ProductCategory.OTHER;
        }
    }

    private ProductStatus parseStatus(String value) {
        if (value == null || value.isBlank()) {
            return ProductStatus.AVAILABLE;
        }
        String normalized = value.trim().toUpperCase();
        if ("ACTIVE".equals(normalized)) {
            return ProductStatus.AVAILABLE;
        }
        try {
            return ProductStatus.valueOf(normalized);
        } catch (IllegalArgumentException ex) {
            return ProductStatus.AVAILABLE;
        }
    }
}
