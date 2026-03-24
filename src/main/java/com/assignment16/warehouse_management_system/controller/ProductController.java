package com.assignment16.warehouse_management_system.controller;

import com.assignment16.warehouse_management_system.model.Product;
import com.assignment16.warehouse_management_system.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;
    
    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    
    /**
     * POST /products: Add new product.
     * Returns 201 Created on success.
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product createProduct(@RequestBody Product product) {
        return productService.saveProduct(product);
    }
    
    /**
     * GET /products/{id}: Retrieve product.
     * Scenario: Returns 200 OK or 404 Not Found.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(product -> ResponseEntity.ok(product))
                .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * PUT /products/{id}/stock: Update quantity.
     * Expects a JSON body like {"quantity": 100}
     */
    @PutMapping("/{id}/stock")
    public ResponseEntity<Product> updateStock(@PathVariable Long id, @RequestBody Map<String, Integer> update) {
        Integer newQuantity = update.get("quantity");
        try {
            Product updatedProduct = productService.updateStock(id, newQuantity);
            return ResponseEntity.ok(updatedProduct);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
}
