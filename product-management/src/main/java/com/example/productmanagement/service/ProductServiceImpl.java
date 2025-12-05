package com.example.productmanagement.service;

import com.example.productmanagement.entity.Product;
import com.example.productmanagement.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {
    
    private final ProductRepository productRepository;
    
    @Autowired
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    
    @Override
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }
    
    @Override
    public Product saveProduct(Product product) {
        // Validation logic can go here
        return productRepository.save(product);
    }
    
    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
    
    @Override
    public List<Product> searchProducts(String keyword) {
        return productRepository.findByNameContaining(keyword);
    }
    
    @Override
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    @Override
    public Page<Product> searchProducts(String name , String category , BigDecimal maxPrice , BigDecimal minPrice , Pageable pageable){
        return productRepository.searchProducts(name, category, minPrice, maxPrice , pageable);
    }

    @Override
    public List<String> findAllCategories() {
        return productRepository.findAllCategories();
    }

    @Override
    public Page<Product> findByNameContaining(String name , String category , BigDecimal maxPrice , BigDecimal minPrice , Pageable pageable){
         return productRepository.searchProducts(name, category, minPrice, maxPrice, pageable);
    }

    @Override
     public List<Product> findAll(Sort sort){
        return productRepository.findAll(sort);
     }


     @Override
public Long countProductsByCategory(String category) {
    return productRepository.countByCategory(category);
}

@Override
public BigDecimal calculateTotalInventoryValue() {
    return productRepository.calculateTotalValue();
}

@Override
public BigDecimal calculateAverageProductPrice() {
    return productRepository.calculateAveragePrice();
}

@Override
public List<Product> findLowStockProducts(int threshold) {
    return productRepository.findLowStockProducts(threshold);
}
     

}
