package com.arun.ecommerce.payment_service.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalPaymentExceptionhandler 
{

    @ExceptionHandler(InvalidOrderException.class)
    public ResponseEntity<Map<String,Object>> handleInvalidOrderException(InvalidOrderException ex)
    {
        return buildErrorResponse(HttpStatus.NOT_FOUND,ex.getMessage());
    }

    @ExceptionHandler(AmountMismatchException.class)
    public ResponseEntity<Map<String,Object>> handleAmountMismatchException(AmountMismatchException ex)
    {
        return buildErrorResponse(HttpStatus.BAD_REQUEST,ex.getMessage());
    }

    @ExceptionHandler(OrderNotEligibleException.class)
    public ResponseEntity<Map<String,Object>> handleOrderNotEligibleException(OrderNotEligibleException ex)
    {
        return buildErrorResponse(HttpStatus.NOT_ACCEPTABLE , ex.getMessage());
    }

    @ExceptionHandler(OrderServiceUnavailableException.class)
    public ResponseEntity<Map<String,Object>> handleOrderServiceUnavailableException(OrderServiceUnavailableException ex)
    {
        return buildErrorResponse(HttpStatus.SERVICE_UNAVAILABLE , ex.getMessage());
    }

    private ResponseEntity<Map<String,Object>> buildErrorResponse(HttpStatus status,String message)
    {
        Map<String,Object> resp = new HashMap<>();

        resp.put("timestamp", LocalDateTime.now());
        resp.put("status", status.value());
        resp.put("message", message);

        return new ResponseEntity<>(resp, status);
    }
}