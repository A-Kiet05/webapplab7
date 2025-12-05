package com.example.productmanagement.service;

import com.example.productmanagement.entity.Product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public interface ProductService {
    
    List<Product> getAllProducts();
    
    Optional<Product> getProductById(Long id);
    
    Product saveProduct(Product product);
    
    void deleteProduct(Long id);
    
    List<Product> searchProducts(String keyword);
    
    List<Product> getProductsByCategory(String category);
    Page<Product> searchProducts(String name , String category , BigDecimal maxPrice , BigDecimal minPrice , Pageable pageable);
    List<String> findAllCategories();
    Page<Product> findByNameContaining(String name , String category , BigDecimal maxPrice , BigDecimal minPrice , Pageable pageable);
    List<Product> findAll(Sort sort);
    Long countProductsByCategory(String category);
BigDecimal calculateTotalInventoryValue();
BigDecimal calculateAverageProductPrice();
List<Product> findLowStockProducts(int threshold);
}
