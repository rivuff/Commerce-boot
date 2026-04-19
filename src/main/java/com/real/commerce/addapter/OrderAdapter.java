package com.real.commerce.addapter;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.real.commerce.DTO.GetOrderResponseDTO;
import com.real.commerce.DTO.OrderItemResponseDTO;
import com.real.commerce.repository.OrderProductsRepository;
import com.real.commerce.schema.Order;
import com.real.commerce.schema.OrderProducts;
import com.real.commerce.schema.OrderStatus;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class OrderAdapter {
    private final OrderProductsRepository orderProductsRepository;
    
    public GetOrderResponseDTO mapToGetOrderResponseDTO(Order order){

        List<OrderProducts> orderProducts = orderProductsRepository.findByOrderId(order.getId());

        List<OrderItemResponseDTO> orderItemResponseDTOs = mapToOrderResponseDTO(orderProducts);

        GetOrderResponseDTO orderResponseDTO = GetOrderResponseDTO.builder()
                                                    .orderStatus(OrderStatus.PROCESSING)
                                                    .id(order.getId())
                                                    .orderItems(orderItemResponseDTOs)
                                                    .createdAt(order.getCreatedAt())
                                                    .build();

        return orderResponseDTO;

    }

    public List<OrderItemResponseDTO> mapToOrderResponseDTO(List<OrderProducts> orderProducts){
        return orderProducts.stream()
                    .map(op -> OrderItemResponseDTO.builder()
                                                .productId(op.getOrder().getId())
                                                .productName(op.getProduct().getTitle())
                                                .productPrice(op.getProduct().getPrice())
                                                .productImage(op.getProduct().getImageUrl())
                                                .quantity(op.getQuantity())
                                                .subtotal(op.getProduct().getPrice().multiply(BigDecimal.valueOf(op.getQuantity())))
                                                .build()
                                            ).collect(Collectors.toList());
    } 
}
