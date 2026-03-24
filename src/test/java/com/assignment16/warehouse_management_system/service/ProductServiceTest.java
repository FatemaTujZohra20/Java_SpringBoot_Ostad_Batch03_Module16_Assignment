package com.assignment16.warehouse_management_system.service;

import com.assignment16.warehouse_management_system.model.Product;
import com.assignment16.warehouse_management_system.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
    
    @Mock
    private ProductRepository productRepository; // Mocking the data layer
    
    @InjectMocks
    private ProductService productService; // Injecting mock into service
    
    private Product sampleProduct;
    
    @BeforeEach
    void setUp() {
        sampleProduct = new Product(1L, "Wireless Mouse", 50, 25.99);
    }
    
    @Test
    @DisplayName("Scenario A: Save product calls repository and returns data")
    void testSaveProduct_Success() {
        // Arrange
        when(productRepository.save(any(Product.class))).thenReturn(sampleProduct);
        
        // Act
        Product savedProduct = productService.saveProduct(new Product());
        
        // Assert
        assertNotNull(savedProduct);
        assertEquals("Wireless Mouse", savedProduct.getName());
        verify(productRepository, times(1)).save(any(Product.class));
    }
    
    @Test
    @DisplayName("Scenario B: Get product by ID when product exists")
    void testGetProductById_Exists() {
        // Arrange
        when(productRepository.findById(1L)).thenReturn(Optional.of(sampleProduct));
        
        // Act
        Optional<Product> foundProduct = productService.getProductById(1L);
        
        // Assert
        assertTrue(foundProduct.isPresent());
        assertEquals(1L, foundProduct.get().getId());
    }
    
    @Test
    @DisplayName("Scenario C: Get product by ID when product does not exist")
    void testGetProductById_NotFound() {
        // Arrange
        when(productRepository.findById(99L)).thenReturn(Optional.empty());
        
        // Act
        Optional<Product> foundProduct = productService.getProductById(99L);
        
        // Assert
        assertFalse(foundProduct.isPresent());
    }

}
