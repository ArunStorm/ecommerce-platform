package com.arun.ecommerce.payment_service.exception;

public class OrderNotEligibleException extends RuntimeException
{
    public OrderNotEligibleException(String message)
    {
        super(message);
    }

}
