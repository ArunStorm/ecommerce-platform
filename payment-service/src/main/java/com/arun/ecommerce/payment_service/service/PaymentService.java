package com.arun.ecommerce.payment_service.service;

import com.arun.ecommerce.payment_service.dto.CreatePaymentRequest;
import com.arun.ecommerce.payment_service.dto.PaymentResponse;

public interface PaymentService {

    PaymentResponse initiatePayment(CreatePaymentRequest request);

}
