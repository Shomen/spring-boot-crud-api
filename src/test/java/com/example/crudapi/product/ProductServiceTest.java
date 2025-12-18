package com.example.crudapi.product;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void testCreateProduct() {
        // Arrange: Create a product and mock repository behavior
        Product product = new Product("Laptop", "High performance laptop", 999.99, "laptop.jpg", "Electronics");
        Product savedProduct = new Product("Laptop", "High performance laptop", 999.99, "laptop.jpg", "Electronics");
        savedProduct.setId(1L);
        
        // Mock: When repository.save() is called, return savedProduct
        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);
        
        // Act: Create product through service
        Product createdProduct = productService.createProduct(product);
        
        // Assert: Verify the product was created correctly
        assertThat(createdProduct).isNotNull();
        assertThat(createdProduct.getId()).isEqualTo(1L);
        assertThat(createdProduct.getName()).isEqualTo("Laptop");
        assertThat(createdProduct.getDescription()).isEqualTo("High performance laptop");
        assertThat(createdProduct.getPrice()).isEqualTo(999.99);
        assertThat(createdProduct.getImage()).isEqualTo("laptop.jpg");
        assertThat(createdProduct.getCategory()).isEqualTo("Electronics");
    }
}
