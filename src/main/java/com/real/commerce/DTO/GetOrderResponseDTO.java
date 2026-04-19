package com.real.commerce.DTO;

import java.time.LocalDateTime;
import java.util.List;

import com.real.commerce.schema.OrderStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class GetOrderResponseDTO {
    private Long id;
    private List<OrderItemResponseDTO> orderItems;
    private OrderStatus orderStatus;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
