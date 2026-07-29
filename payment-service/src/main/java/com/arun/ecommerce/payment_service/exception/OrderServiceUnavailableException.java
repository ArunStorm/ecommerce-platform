package com.arun.ecommerce.payment_service.exception;

public class OrderServiceUnavailableException extends RuntimeException {

    public OrderServiceUnavailableException(String message) 
    {
        super(message);
    }
}
