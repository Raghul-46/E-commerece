package com.ecommerce.repositories;

import com.ecommerce.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // 🚩 This replaces the old findByUserId(Long userId)
    // It tells JPA to look for the 'Id' field inside the 'user' object
    List<Order> findByUser_Id(Long userId);
}