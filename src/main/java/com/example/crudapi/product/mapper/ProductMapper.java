package com.example.crudapi.product.mapper;

import com.example.crudapi.product.Product;
import com.example.crudapi.product.dto.ProductRequestDTO;
import com.example.crudapi.product.dto.ProductResponseDTO;

import java.util.List;
import java.util.stream.Collectors;

public class ProductMapper {
    
    // Convert ProductRequestDTO to Product Entity
    public static Product toEntity(ProductRequestDTO dto) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setImage(dto.getImage());
        product.setCategory(dto.getCategory());
        return product;
    }
    
    // Convert Product Entity to ProductResponseDTO
    public static ProductResponseDTO toResponseDTO(Product product) {
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setImage(product.getImage());
        dto.setCategory(product.getCategory());
        return dto;
    }
    
    // Convert List of Products to List of ProductResponseDTOs
    public static List<ProductResponseDTO> toResponseDTOList(List<Product> products) {
        return products.stream()
                .map(ProductMapper::toResponseDTO)
                .collect(Collectors.toList());
    }
    
    // Update existing Product with ProductRequestDTO data
    public static void updateEntityFromDTO(Product product, ProductRequestDTO dto) {
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setImage(dto.getImage());
        product.setCategory(dto.getCategory());
    }
}