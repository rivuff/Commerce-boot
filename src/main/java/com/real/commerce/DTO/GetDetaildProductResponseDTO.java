package com.real.commerce.DTO;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class GetDetaildProductResponseDTO {
    private String title;

    private String description;

    private BigDecimal price;

    private GetCategoryResponseDTO category;

    private String imageURL;

    private BigDecimal rating;
}

