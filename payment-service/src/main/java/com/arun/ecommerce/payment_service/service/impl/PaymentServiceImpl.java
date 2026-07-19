package com.arun.ecommerce.payment_service.service.impl;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.arun.ecommerce.payment_service.dto.CreatePaymentRequest;
import com.arun.ecommerce.payment_service.dto.PaymentResponse;
import com.arun.ecommerce.payment_service.entity.Payment;
import com.arun.ecommerce.payment_service.entity.PaymentStatus;
import com.arun.ecommerce.payment_service.repository.PaymentRepository;
import com.arun.ecommerce.payment_service.service.PaymentService;

@Service
public class PaymentServiceImpl implements PaymentService
{

    private final PaymentRepository paymentRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository) 
    {
        this.paymentRepository = paymentRepository;
    }

    @Override
    public PaymentResponse initiatePayment(CreatePaymentRequest request)
    {
        
        validateRequest(request);

        Payment payment = new Payment();

        payment.setOrderId(request.getOrderId());
        payment.setPaymentId(UUID.randomUUID());
        payment.setAmount(request.getAmount());
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setAttemptNumber(1);
        payment.setStatus(PaymentStatus.INITIATED);
        payment.setGatewayTransactionId(null);
        payment.setFailureReason(null);
        payment.setCreatedBy("SYSTEM");
        payment.setCreatedTime(LocalDateTime.now());
        payment.setUpdatedBy("SYSTEM");
        payment.setUpdatedTime(LocalDateTime.now());

        Payment savedPayment = paymentRepository.save(payment);

        PaymentResponse response = new PaymentResponse();

        response.setPaymentId(savedPayment.getPaymentId());
        response.setOrderId(savedPayment.getOrderId());
        response.setStatus(savedPayment.getStatus());
        response.setAttemptNumber(savedPayment.getAttemptNumber());
        response.setMessage("Payment Initiated ");

        return response;
    }

    private void validateRequest(CreatePaymentRequest request)
    {
        if(request == null)
        {
            throw new RuntimeException("Request is empty");
        }

        if(request.getOrderId() == null)
        {
            throw new RuntimeException("Order Id is Mandatory");
        }

        if(request.getPaymentMethod()==null)
        {
            throw new RuntimeException("Payment Method is Mandatory");
        }

        if(request.getAmount() == null || request.getAmount().signum() <= 0)
        {
            throw new RuntimeException("Order amount is invalid");
        }
    }

}
