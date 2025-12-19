package com.example.crudapi.product;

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

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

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
        mockMvc = MockMvcBuilders.standaloneSetup(productController).build();
        objectMapper = new ObjectMapper();
    }
    
    @Test
    void testCreateProduct() throws Exception {
        // Arrange: Create a product and mock repository behavior
        Product product = new Product("Laptop", "High performance laptop", 999.99, "laptop.jpg", "Electronics");
        Product savedProduct = new Product("Laptop", "High performance laptop", 999.99, "laptop.jpg", "Electronics");
        savedProduct.setId(1L);
        
        // Mock: When repository.save() is called, return savedProduct
        when(productService.createProduct(any(Product.class))).thenReturn(savedProduct);
        
        // Act & Assert: Perform POST request and verify response
        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(product)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Laptop"))
                .andExpect(jsonPath("$.description").value("High performance laptop"))
                .andExpect(jsonPath("$.price").value(999.99))
                .andExpect(jsonPath("$.image").value("laptop.jpg"))
                .andExpect(jsonPath("$.category").value("Electronics"));
    }
}
