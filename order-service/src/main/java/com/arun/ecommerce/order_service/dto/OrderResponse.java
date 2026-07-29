package com.arun.ecommerce.order_service.dto;

import java.util.UUID;

import com.arun.ecommerce.order_service.entity.OrderStatus;

import lombok.Data;

@Data
public class OrderResponse 
{
    private UUID orderId;

    private Double amount;

    private OrderStatus status;
}
