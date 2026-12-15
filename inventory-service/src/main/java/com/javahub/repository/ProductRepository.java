package com.javahub.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javahub.entity.Product;
import com.javahub.entity.ProductCategory;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategory(ProductCategory category);

    boolean existsBySku(String sku);

}
