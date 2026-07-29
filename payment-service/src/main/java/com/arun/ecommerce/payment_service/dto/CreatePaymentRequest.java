package com.arun.ecommerce.payment_service.dto;

import java.math.BigDecimal;
import java.util.UUID;

import com.arun.ecommerce.payment_service.entity.PaymentMethod;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreatePaymentRequest {

    private UUID orderId;

    @Min(1)
    private BigDecimal amount;

    @NotBlank
    private PaymentMethod paymentMethod;

    private String status;

}
