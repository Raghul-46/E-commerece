package com.ecommerce.services;

import com.ecommerce.dtos.OrderDto;
import java.util.List;

public interface OrderService {
    OrderDto createOrder(OrderDto orderDto);
    OrderDto getOrderById(Long orderId);
    List<OrderDto> getOrdersByUser(Long userId);
    OrderDto updateOrderStatus(Long orderId, String status);
    
    // Add this new method:
    List<OrderDto> getAllOrders();
}