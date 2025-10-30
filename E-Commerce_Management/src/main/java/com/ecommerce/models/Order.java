package com.ecommerce.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🚩 MODIFIED: Replaced 'Long userId' with a real User relationship
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id") // This matches your old 'userId' column
    private User user;

    @Column(length = 1000)
    private String productInfo;

    private String status;

    private LocalDateTime orderDate;

    // Add totalAmount column
    private Double totalAmount;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    // 🚩 MODIFIED: Getters and setters now use the User object
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getProductInfo() { return productInfo; }
    public void setProductInfo(String productInfo) { this.productInfo = productInfo; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }
}