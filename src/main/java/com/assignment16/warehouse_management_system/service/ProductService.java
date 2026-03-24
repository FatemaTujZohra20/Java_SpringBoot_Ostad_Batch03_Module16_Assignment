package com.assignment16.warehouse_management_system.service;

import com.assignment16.warehouse_management_system.model.Product;
import com.assignment16.warehouse_management_system.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    /**
     * Requirement: Add a new product.
     */
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }
    
    /**
     * Requirement: Retrieve a product by ID.
     */
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }
    
    /**
     * Requirement: Update quantity.
     * Business Logic: Find the product first, then update fields.
     */
    public Product updateStock(Long id, Integer newQuantity) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        
        product.setQuantity(newQuantity);
        return productRepository.save(product);
    }
}
