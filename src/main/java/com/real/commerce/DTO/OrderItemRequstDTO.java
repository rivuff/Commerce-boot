package com.real.commerce.DTO;

import com.real.commerce.schema.OrderProducts;
import com.real.commerce.schema.Product;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class OrderItemRequstDTO {
    private Long productId;
    private int quantity;
}
