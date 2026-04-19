package com.real.commerce.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.real.commerce.DTO.CreateOrderRequestDTO;
import com.real.commerce.DTO.GetOrderResponseDTO;
import com.real.commerce.DTO.OrderItemRequstDTO;
import com.real.commerce.addapter.OrderAdapter;
import com.real.commerce.exception.ResourceNotFoundException;
import com.real.commerce.repository.OrderProductsRepository;
import com.real.commerce.repository.OrderRepository;
import com.real.commerce.repository.ProductRepository;
import com.real.commerce.schema.Order;
import com.real.commerce.schema.OrderProducts;
import com.real.commerce.schema.OrderStatus;
import com.real.commerce.schema.Product;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
    

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final OrderProductsRepository orderProductsRepository;
    private final OrderAdapter orderAdapter;



    @Transactional
    public GetOrderResponseDTO createOrder(CreateOrderRequestDTO createOrderRequestDTO){
        Order order = Order.builder().status(OrderStatus.PENDING).build();

        orderRepository.save(order);

        if(createOrderRequestDTO.getOrderItems() != null){
            List<Long> orderIds = createOrderRequestDTO.getOrderItems().stream()
                                    .map(ord -> ord.getProductId()).collect(Collectors.toList());
        
            List<Product> products = productRepository.findAllById(orderIds);

            Map<Long, Product> productMap = products.stream().collect(Collectors.toMap(Product::getId, Function.identity()));

            for(Long id : orderIds){
                if(!productMap.containsKey(id)){
                    throw new ResourceNotFoundException("No product with this id: "+ id + " found");
                }
            }

            List<OrderProducts> orderProducts = new ArrayList<>();

            for(OrderItemRequstDTO idto : createOrderRequestDTO.getOrderItems()){
                Product product = productMap.get(idto.getProductId());

                OrderProducts orderProduct = OrderProducts.builder()
                                                    .order(order)
                                                    .product(productMap.get(product.getId()))
                                                    .quantity(idto.getQuantity())
                                                    .build();

                orderProducts.add(orderProduct);
            }

            orderProductsRepository.saveAll(orderProducts);
        }

        
        return orderAdapter.mapToGetOrderResponseDTO(order);
    }

    public GetOrderResponseDTO getOrderById(Long id){

        Order order = orderRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("No order with id" + id + "has been found")
        );

        return orderAdapter.mapToGetOrderResponseDTO(order);
    }

    public List<GetOrderResponseDTO> findAllOrders(){
        List<Order> orders =  orderRepository.findAll();

        List<GetOrderResponseDTO> orderResponseDTOs = orders.stream().map( ord -> 
                                    orderAdapter.mapToGetOrderResponseDTO(ord)
        ).collect(Collectors.toList());

        return orderResponseDTOs;
    }
}
