package com.example.crudapi.product;

import com.example.crudapi.product.dto.ProductRequestDTO;
import com.example.crudapi.product.dto.ProductResponseDTO;
import com.example.crudapi.product.mapper.ProductMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(@Valid @RequestBody ProductRequestDTO productDTO) {
        Product product = ProductMapper.toEntity(productDTO);
        Product createdProduct = productService.createProduct(product);
        ProductResponseDTO responseDTO = ProductMapper.toResponseDTO(createdProduct);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        ProductResponseDTO responseDTO = ProductMapper.toResponseDTO(product);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }
    
    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        List<ProductResponseDTO> responseDTOs = ProductMapper.toResponseDTOList(products);
        return new ResponseEntity<>(responseDTOs, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequestDTO productDTO) {
        Product product = productService.getProductById(id); // This will throw exception if not found
        ProductMapper.updateEntityFromDTO(product, productDTO);
        Product updatedProduct = productService.updateProduct(id, product);
        ProductResponseDTO responseDTO = ProductMapper.toResponseDTO(updatedProduct);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}