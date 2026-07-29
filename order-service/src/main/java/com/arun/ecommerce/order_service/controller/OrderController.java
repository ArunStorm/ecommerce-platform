package com.arun.ecommerce.order_service.controller;

import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arun.ecommerce.order_service.dto.CreateOrderRequest;
import com.arun.ecommerce.order_service.dto.OrderResponse;
import com.arun.ecommerce.order_service.entity.Order;
import com.arun.ecommerce.order_service.service.OrderService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService)
    {
        this.orderService = orderService;
    }
    
    
    @PostMapping
    public Order createOrder(@Valid @RequestBody CreateOrderRequest request)
    {
        return orderService.createOrder(request);
    }

    @GetMapping("/{id}")
    public OrderResponse getOrder(@PathVariable UUID id) 
    {
        return orderService.getOrderById(id);
    }

}
