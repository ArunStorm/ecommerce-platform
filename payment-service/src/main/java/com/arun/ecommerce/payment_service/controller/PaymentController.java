package com.arun.ecommerce.payment_service.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arun.ecommerce.payment_service.dto.CreatePaymentRequest;
import com.arun.ecommerce.payment_service.dto.PaymentResponse;
import com.arun.ecommerce.payment_service.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/initiate")
    public PaymentResponse initiatePayment(@RequestBody CreatePaymentRequest request) {

        return paymentService.initiatePayment(request);
    }
}