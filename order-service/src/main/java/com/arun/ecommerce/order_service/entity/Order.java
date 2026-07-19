package com.arun.ecommerce.order_service.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Table(name = "orders") 
@Data
public class Order {

    @Id
    private UUID id;

    private String userId;

    private String productId; 

    private Integer quantity;

    private Double amount;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private String createdBy;

    private String updatedBy;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}