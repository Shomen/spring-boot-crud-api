package com.example.crudapi.product;

import com.example.crudapi.exception.GlobalExceptionHandler;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.example.crudapi.product.dto.ProductRequestDTO;
import com.example.crudapi.product.dto.ProductResponseDTO;

@ExtendWith(MockitoExtension.class)
public class ProductControllerTest {
    
    private MockMvc mockMvc;
    
    @Mock
    private ProductService productService;
    
    @InjectMocks
    private ProductController productController;
    
    private ObjectMapper objectMapper;
    
    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(productController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
        objectMapper = new ObjectMapper();
    }
    
    @Test
    void testCreateProduct() throws Exception {
        // Arrange
        ProductRequestDTO productDTO = new ProductRequestDTO("Laptop", "High performance laptop", 999.99, "laptop.jpg", "Electronics");
        Product savedProduct = new Product("Laptop", "High performance laptop", 999.99, "laptop.jpg", "Electronics");
        savedProduct.setId(1L);
        
        when(productService.createProduct(any(Product.class))).thenReturn(savedProduct);
        
        // Act & Assert
        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(productDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Laptop"))
                .andExpect(jsonPath("$.description").value("High performance laptop"))
                .andExpect(jsonPath("$.price").value(999.99))
                .andExpect(jsonPath("$.image").value("laptop.jpg"))
                .andExpect(jsonPath("$.category").value("Electronics"));
    }

    @Test
    void testGetProductById() throws Exception {
        // Arrange
        Long productId = 1L;
        Product product = new Product("Laptop", "High performance laptop", 999.99, "laptop.jpg", "Electronics");
        product.setId(productId);
        
        when(productService.getProductById(productId)).thenReturn(product);
        
        // Act & Assert
        mockMvc.perform(get("/api/products/{id}", productId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(productId))
                .andExpect(jsonPath("$.name").value("Laptop"));
    }

    @Test
    void testGetAllProducts() throws Exception {
        // Arrange
        Product product1 = new Product("Laptop", "High performance laptop", 999.99, "laptop.jpg", "Electronics");
        product1.setId(1L);
        Product product2 = new Product("Phone", "Smartphone", 699.99, "phone.jpg", "Electronics");
        product2.setId(2L);
        
        when(productService.getAllProducts()).thenReturn(List.of(product1, product2));
        
        // Act & Assert
        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].name").value("Laptop"))
                .andExpect(jsonPath("$[1].name").value("Phone"));
    }

    @Test
    void testUpdateProduct() throws Exception {
        // Arrange
        Long productId = 1L;
        ProductRequestDTO productDTO = new ProductRequestDTO("Gaming Laptop", "High performance gaming laptop", 1299.99, "gaming-laptop.jpg", "Electronics");
        
        Product existingProduct = new Product("Laptop", "High performance laptop", 999.99, "laptop.jpg", "Electronics");
        existingProduct.setId(productId);
        
        Product updatedProduct = new Product("Gaming Laptop", "High performance gaming laptop", 1299.99, "gaming-laptop.jpg", "Electronics");
        updatedProduct.setId(productId);
        
        when(productService.getProductById(productId)).thenReturn(existingProduct);
        when(productService.updateProduct(any(Long.class), any(Product.class))).thenReturn(updatedProduct);
        
        // Act & Assert
        mockMvc.perform(put("/api/products/{id}", productId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(productDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Gaming Laptop"))
                .andExpect(jsonPath("$.price").value(1299.99));
    }

    @Test
    void testDeleteProduct() throws Exception {
        // Arrange
        Long productId = 1L;
        
        // Act & Assert
        mockMvc.perform(delete("/api/products/{id}", productId))
                .andExpect(status().isNoContent());
        
        verify(productService).deleteProduct(productId);
    }

    @Test
    void testGetProductById_NotFound() throws Exception {
        // Arrange
        Long productId = 999L;
        
        when(productService.getProductById(productId))
            .thenThrow(new ProductNotFoundException(productId));
        
        // Act & Assert
        mockMvc.perform(get("/api/products/{id}", productId))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").value("Product not found with id: 999"))
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @Test
    void testCreateProduct_ValidationError() throws Exception {
        // Arrange: Create DTO with invalid data (missing name)
        ProductRequestDTO invalidDTO = new ProductRequestDTO(null, "Description", 999.99, "image.jpg", "Electronics");
        
        // Act & Assert
        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors.name").exists());
    }

    @Test
    void testCreateProduct_InvalidPrice() throws Exception {
        // Arrange: Create product with negative price
        Product invalidProduct = new Product("Laptop", "Description", -100.0, "image.jpg", "Electronics");
        
        // Act & Assert
        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidProduct)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.price").exists());
    }
}
