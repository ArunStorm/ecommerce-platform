package com.arun.ecommerce.payment_service.dto;

import java.util.UUID;

import com.arun.ecommerce.payment_service.entity.PaymentStatus;

import lombok.Data;

@Data
public class PaymentResponse {

    private UUID paymentId;

    private UUID orderId;

    private PaymentStatus status;

    private Integer attemptNumber;

    private String message;

}
