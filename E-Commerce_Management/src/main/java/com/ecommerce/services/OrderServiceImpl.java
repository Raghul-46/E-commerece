package com.ecommerce.services;

import com.ecommerce.dtos.OrderDto;
import com.ecommerce.models.Order;
import com.ecommerce.models.User; // 🚩 ADDED IMPORT
import com.ecommerce.repositories.OrderRepository;
import com.ecommerce.repositories.UserRepository; // 🚩 ADDED IMPORT
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository; // 🚩 ADDED: Need this to find the User

    // Utility method for converting Order entity to OrderDto
    private OrderDto convertToDto(Order order) {
        OrderDto dto = new OrderDto();
        // 🚩 MODIFIED: Exclude the 'user' object from the copy
        BeanUtils.copyProperties(order, dto, "user"); 
        
        // 🚩 MODIFIED: Manually set the userId from the User object
        if (order.getUser() != null) {
            dto.setUserId(order.getUser().getId());
        }

        if (order.getOrderDate() != null)
            dto.setOrderDate(order.getOrderDate().toString());
        return dto;
    }

    @Override
    public OrderDto createOrder(OrderDto orderDto) {
        Order order = new Order();
        // 🚩 MODIFIED: Exclude 'userId' from the copy (we set it manually)
        BeanUtils.copyProperties(orderDto, order, "userId");

        // 🚩 MODIFIED: Find the User entity from the userId in the DTO
        if (orderDto.getUserId() == null) {
            throw new RuntimeException("Order must have a customer (userId)");
        }
        User customer = userRepository.findById(orderDto.getUserId())
                .orElseThrow(() -> new RuntimeException("Customer user not found with ID: " + orderDto.getUserId()));
        
        order.setUser(customer); // Set the full User object

        if (orderDto.getOrderDate() != null) {
            order.setOrderDate(LocalDateTime.parse(orderDto.getOrderDate()));
        } else {
            order.setOrderDate(LocalDateTime.now());
        }

        order = orderRepository.save(order);
        
        return convertToDto(order); // Uses the fixed helper
    }

    @Override
    public OrderDto getOrderById(Long orderId) {
        Order order = orderRepository.findById(orderId).orElse(null);
        if (order == null) return null;
        
        return convertToDto(order); // Uses the fixed helper
    }

    /**
     * Retrieves all orders from the database.
     */
    @Override
    public List<OrderDto> getAllOrders() {
        List<Order> orders = orderRepository.findAll();
        
        return orders.stream()
                .map(this::convertToDto) // Uses the fixed helper
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderDto> getOrdersByUser(Long userId) {
        // 🚩 MODIFIED: Call the new repository method
        List<Order> orders = orderRepository.findByUser_Id(userId); 
        return orders.stream()
                .map(this::convertToDto) // Uses the fixed helper
                .collect(Collectors.toList());
    }

    @Override
    public OrderDto updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId).orElse(null);
        if (order == null) return null;
        
        order.setStatus(status);
        order = orderRepository.save(order);
        
        return convertToDto(order); // Uses the fixed helper
    }
}