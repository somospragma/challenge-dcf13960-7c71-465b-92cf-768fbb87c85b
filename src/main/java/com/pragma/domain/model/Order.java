package com.pragma.domain.model;

public class Order {
    private Long id;
    private Customer customer;
    private List<Product> products;
    private LocalDateTime orderDate;
    private OrderStatus status;

    // Constructors, getters, and setters
}