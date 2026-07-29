package com.arun.ecommerce.payment_service.dto;

import java.math.BigDecimal;
import java.util.UUID;

import lombok.Data;

@Data
public class OrderResponse 
{
    private UUID orderId;

    private BigDecimal amount;

    private String status;
}
