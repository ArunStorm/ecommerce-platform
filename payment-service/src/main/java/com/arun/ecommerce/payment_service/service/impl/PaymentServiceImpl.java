package com.arun.ecommerce.payment_service.service.impl;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.arun.ecommerce.payment_service.client.OrderClient;
import com.arun.ecommerce.payment_service.dto.CreatePaymentRequest;
import com.arun.ecommerce.payment_service.dto.OrderResponse;
import com.arun.ecommerce.payment_service.dto.PaymentResponse;
import com.arun.ecommerce.payment_service.dto.UpdateOrderStatusRequest;
import com.arun.ecommerce.payment_service.entity.Payment;
import com.arun.ecommerce.payment_service.entity.PaymentStatus;
import com.arun.ecommerce.payment_service.exception.AmountMismatchException;
import com.arun.ecommerce.payment_service.exception.InvalidOrderException;
import com.arun.ecommerce.payment_service.exception.OrderNotEligibleException;
import com.arun.ecommerce.payment_service.repository.PaymentRepository;
import com.arun.ecommerce.payment_service.service.PaymentService;

@Service
public class PaymentServiceImpl implements PaymentService
{

    private final PaymentRepository paymentRepository;
    private final OrderClient orderClient;

    public PaymentServiceImpl(PaymentRepository paymentRepository,OrderClient orderClient)
    {
        this.paymentRepository = paymentRepository;
        this.orderClient = orderClient;        
    }

    @Override
    public PaymentResponse initiatePayment(CreatePaymentRequest request)
    {
        OrderResponse orderResponse = orderClient.getOrderById(request.getOrderId());

        validateRequest(request,orderResponse);

        Payment payment = new Payment();

        payment.setOrderId(request.getOrderId());
        payment.setPaymentId(UUID.randomUUID());
        payment.setAmount(orderResponse.getAmount());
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

        boolean paymentSuccessful = paymentProcess(savedPayment);

        if (paymentSuccessful)
        {
            savedPayment.setStatus(PaymentStatus.SUCCESS);
            savedPayment.setUpdatedBy("SYSTEM");
            savedPayment.setUpdatedTime(LocalDateTime.now());

            paymentRepository.save(savedPayment);

            UpdateOrderStatusRequest statusRequest = new UpdateOrderStatusRequest();
            statusRequest.setOrderStatus("PAYMENT_COMPLETED");

            orderClient.updateOrderStatus(savedPayment.getOrderId(),statusRequest);
        }
        else
        {
            savedPayment.setStatus(PaymentStatus.FAILED);
            savedPayment.setFailureReason("Payment processing failed");
            savedPayment.setUpdatedBy("SYSTEM");
            savedPayment.setUpdatedTime(LocalDateTime.now());

            paymentRepository.save(savedPayment);
        }

        PaymentResponse response = new PaymentResponse();

        response.setPaymentId(savedPayment.getPaymentId());
        response.setOrderId(savedPayment.getOrderId());
        response.setStatus(savedPayment.getStatus());
        response.setAttemptNumber(savedPayment.getAttemptNumber());

        if (paymentSuccessful)
        {
            response.setMessage("Payment completed successfully");
        }
        else
        {
            response.setMessage("Payment failed");
        }

        return response;
    }

    private boolean paymentProcess(Payment payment)
    {
        // Simulating payment gateway processing
        return true;
    }

    private void validateRequest(CreatePaymentRequest request,OrderResponse orderResponse)
    {
        if(request == null)
        {
            throw new RuntimeException("Request is empty");
        }

        if(request.getOrderId() == null)
        {
            throw new InvalidOrderException("Order Id is Mandatory");
        }

        if(request.getPaymentMethod()==null)
        {
            throw new RuntimeException("Payment Method is Mandatory");
        }

        

        if(request.getAmount() == null || request.getAmount().signum() <= 0)
        {
            throw new RuntimeException("Order amount is invalid");
        }

        if(orderResponse.getAmount().compareTo(request.getAmount()) != 0)
        {
            throw new AmountMismatchException("Amount Mismatch");
        }

        if(!"PENDING_PAYMENT".equals(orderResponse.getStatus()))
        {
            throw new OrderNotEligibleException("Order is not eligible for payment");
        }
    }

}
