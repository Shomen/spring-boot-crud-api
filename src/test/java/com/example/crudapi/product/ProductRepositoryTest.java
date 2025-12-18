package com.example.crudapi.product;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
@ActiveProfiles("test")
public class ProductRepositoryTest {
    @Autowired
    private ProductRepository productRepository;

    @Test
    void testSaveProduct() {
        Product product = new Product("Product 1", "Description 1", 100.0, "image1.jpg", "Category 1");
        Product savedProduct = productRepository.save(product);
        
        // Assert that the product was saved
        assertThat(product.getId()).isNotNull();
        assertThat(product.getName()).isEqualTo("Product 1");
        assertThat(product.getDescription()).isEqualTo("Description 1");
        assertThat(product.getPrice()).isEqualTo(100.0);
        assertThat(product.getImage()).isEqualTo("image1.jpg");
        assertThat(product.getCategory()).isEqualTo("Category 1");

        // Verify that the product was saved
        Product foundProduct = productRepository.findById(savedProduct.getId()).orElse(null);
        assertThat(foundProduct).isNotNull();
        assertThat(foundProduct.getName()).isEqualTo("Product 1");
        assertThat(foundProduct.getDescription()).isEqualTo("Description 1");
        assertThat(foundProduct.getPrice()).isEqualTo(100.0);
        assertThat(foundProduct.getImage()).isEqualTo("image1.jpg");
        assertThat(foundProduct.getCategory()).isEqualTo("Category 1");
    }
}
