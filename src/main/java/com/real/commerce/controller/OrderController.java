package com.real.commerce.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.real.commerce.DTO.CreateOrderRequestDTO;
import com.real.commerce.DTO.GetOrderResponseDTO;
import com.real.commerce.exception.ResourceNotFoundException;
import com.real.commerce.service.OrderService;
import com.real.commerce.utils.ApiResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<ApiResponse<GetOrderResponseDTO>> createOrder(@RequestBody CreateOrderRequestDTO orderRequestDTO){

        GetOrderResponseDTO orderResponseDTO = orderService.createOrder(orderRequestDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                            .body(ApiResponse.success(orderResponseDTO, "new Order has been created"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<GetOrderResponseDTO>>> getAllOrders(){
        List<GetOrderResponseDTO> getOrderResponseDTOs = orderService.findAllOrders();

        if(getOrderResponseDTOs.size() == 0){
            throw new ResourceNotFoundException("No orders found in the DB");
        }

        return ResponseEntity.status(HttpStatus.OK)
                        .body(ApiResponse.success(getOrderResponseDTOs, "All orders are found"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GetOrderResponseDTO>> getOrderById(@PathVariable Long id ){

        GetOrderResponseDTO orderResponseDTO = orderService.getOrderById(id);

        return ResponseEntity.status(HttpStatus.OK).body(
            ApiResponse.success(orderResponseDTO, "Order with id: " + id + " has been fetched successfully")
        );
    }
    
}
