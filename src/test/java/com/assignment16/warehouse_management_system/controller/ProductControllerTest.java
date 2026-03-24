package com.assignment16.warehouse_management_system.controller;

import com.assignment16.warehouse_management_system.model.Product;
import com.assignment16.warehouse_management_system.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {
    
    @Autowired
    private MockMvc mockMvc; // Mocking the HTTP request/response
    
    @MockitoBean
    private ProductService productService; // Mocking the service layer
    
    @Autowired
    private ObjectMapper objectMapper; // To convert Objects to JSON strings
    
    @Test
    @DisplayName("Scenario A: POST /products returns 201 and JSON data")
    void testCreateProduct_Success() throws Exception {
        Product product = new Product(1L, "Wireless Mouse", 50, 25.99);
        when(productService.saveProduct(any(Product.class))).thenReturn(product);
        
        mockMvc.perform(post("/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(product)))
                .andExpect(status().isCreated()) // Verify 201 status
                .andExpect(jsonPath("$.name").value("Wireless Mouse"))
                .andExpect(jsonPath("$.id").value(1));
    }
    
    @Test
    @DisplayName("Scenario B: GET /products/{id} returns 200 OK")
    void testGetProduct_Success() throws Exception {
        Product product = new Product(1L, "Wireless Mouse", 50, 25.99);
        when(productService.getProductById(1L)).thenReturn(Optional.of(product));
        
        mockMvc.perform(get("/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Wireless Mouse"));
    }
    
    @Test
    @DisplayName("Scenario C: GET /products/{id} returns 404 for missing ID")
    void testGetProduct_NotFound() throws Exception {
        when(productService.getProductById(99L)).thenReturn(Optional.empty());
        
        mockMvc.perform(get("/products/99"))
                .andExpect(status().isNotFound()); // Verify 404 status
    }
}
