package com.example.crudapi.product;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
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

    @Test
    void testGetProductById() {
        // Arrange
        Long productId = 1L;
        Product product = new Product("Laptop", "High performance laptop", 999.99, "laptop.jpg", "Electronics");
        product.setId(productId);
        
        when(productRepository.findById(productId)).thenReturn(Optional.of(product));
        
        // Act
        Product foundProduct = productService.getProductById(productId);
        
        // Assert
        assertThat(foundProduct).isNotNull();
        assertThat(foundProduct.getId()).isEqualTo(productId);
        assertThat(foundProduct.getName()).isEqualTo("Laptop");
    }

    @Test
    void testGetAllProducts() {
        // Arrange
        Product product1 = new Product("Laptop", "High performance laptop", 999.99, "laptop.jpg", "Electronics");
        product1.setId(1L);
        Product product2 = new Product("Phone", "Smartphone", 699.99, "phone.jpg", "Electronics");
        product2.setId(2L);
        
        when(productRepository.findAll()).thenReturn(List.of(product1, product2));
        
        // Act
        List<Product> products = productService.getAllProducts();
        
        // Assert
        assertThat(products).hasSize(2);
        assertThat(products.get(0).getName()).isEqualTo("Laptop");
        assertThat(products.get(1).getName()).isEqualTo("Phone");
    }

    @Test
    void testUpdateProduct() {
        // Arrange
        Long productId = 1L;
        Product existingProduct = new Product("Laptop", "High performance laptop", 999.99, "laptop.jpg", "Electronics");
        existingProduct.setId(productId);
        
        Product updatedProduct = new Product("Gaming Laptop", "High performance gaming laptop", 1299.99, "gaming-laptop.jpg", "Electronics");
        updatedProduct.setId(productId);
        
        when(productRepository.findById(productId)).thenReturn(Optional.of(existingProduct));
        when(productRepository.save(any(Product.class))).thenReturn(updatedProduct);
        
        // Act
        Product result = productService.updateProduct(productId, updatedProduct);
        
        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Gaming Laptop");
        assertThat(result.getPrice()).isEqualTo(1299.99);
    }

    @Test
    void testDeleteProduct() {
        // Arrange
        Long productId = 1L;
        
        // Act
        productService.deleteProduct(productId);
        
        // Assert
        verify(productRepository).deleteById(productId);
    }
}
