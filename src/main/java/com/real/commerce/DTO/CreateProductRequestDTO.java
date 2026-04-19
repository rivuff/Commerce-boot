package com.real.commerce.DTO;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@AllArgsConstructor
@RequiredArgsConstructor
@Data
@Builder
public class CreateProductRequestDTO {
    private String title;

    private String description;

    private BigDecimal price;

    private Long categoryId;

    private String imageURL;

    private BigDecimal rating;
}
