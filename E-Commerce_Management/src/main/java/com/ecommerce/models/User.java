package com.ecommerce.models;

import jakarta.persistence.*;
import java.util.List; // 🚩 ADDED IMPORT

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    private String fullName;
    private String phone;
    
    // Add role field
    private String role; // customer, seller, admin

    // 🚩 ADDED: Relationship to Products (as a Seller)
    @OneToMany(
        mappedBy = "user", 
        cascade = CascadeType.ALL, // This is the cascade delete
        orphanRemoval = true, 
        fetch = FetchType.LAZY
    )
    private List<Product> products;

    // 🚩 ADDED: Relationship to Orders (as a Customer)
    @OneToMany(
        mappedBy = "user", 
        cascade = CascadeType.ALL, // This is the cascade delete
        orphanRemoval = true, 
        fetch = FetchType.LAZY
    )
    private List<Order> orders;


    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    // 🚩 ADDED: Getters and Setters for new lists
    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}