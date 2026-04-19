package com.real.commerce.addapter;

import org.springframework.stereotype.Component;

import com.real.commerce.DTO.CreateProductResponseDTO;
import com.real.commerce.DTO.GetCategoryResponseDTO;
import com.real.commerce.DTO.GetDetaildProductResponseDTO;
import com.real.commerce.DTO.GetProductResponseDTO;
import com.real.commerce.schema.Product;

@Component
public class ProductAdapter {
    
    public CreateProductResponseDTO mapToCreateProductResponseDTO(Product product){
        CreateProductResponseDTO productResponseDTO = 
                            CreateProductResponseDTO.builder()
                            .title(product.getTitle())
                            .description(product.getDescription())
                            .price(product.getPrice())
                            .imageURL(product.getImageUrl())
                            .rating(product.getRating())
                            .build();

        return productResponseDTO;
    }

    public GetProductResponseDTO mapToGetProductResponseDTO(Product product) {
        return GetProductResponseDTO.builder()
                .title(product.getTitle())
                .description(product.getDescription())
                .price(product.getPrice())
                .imageURL(product.getImageUrl())
                .rating(product.getRating())
                .build();
    }

    public GetDetaildProductResponseDTO mapToGetDetailedProductResponseDTO(Product product) {
        GetCategoryResponseDTO category = GetCategoryResponseDTO.builder()
                .id(product.getCategory().getId())
                .name(product.getCategory().getName())
                .createdAt(product.getCategory().getCreatedAt())
                .updatedAt(product.getCategory().getUpdatedAt())
                .build();

        return GetDetaildProductResponseDTO.builder()
                .title(product.getTitle())
                .description(product.getDescription())
                .price(product.getPrice())
                .category(category)
                .imageURL(product.getImageUrl())
                .rating(product.getRating())
                .build();
    }
}
