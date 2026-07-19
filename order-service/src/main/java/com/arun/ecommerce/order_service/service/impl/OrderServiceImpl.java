package com.arun.ecommerce.order_service.service.impl;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.arun.ecommerce.order_service.dto.CreateOrderRequest;
import com.arun.ecommerce.order_service.entity.Order;
import com.arun.ecommerce.order_service.entity.OrderStatus;
import com.arun.ecommerce.order_service.exception.OrderNotFoundException;
import com.arun.ecommerce.order_service.repository.OrderRepository;
import com.arun.ecommerce.order_service.service.OrderService;

@Service
public class OrderServiceImpl implements  OrderService {

    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository)
    {
        this.orderRepository = orderRepository;
    }

    @Override
    public Order getOrderById(UUID id) 
    {

        return orderRepository.findById(id)
                .orElseThrow(() ->new OrderNotFoundException("Order not found"));
    }

    @Override
    public Order createOrder(CreateOrderRequest request)
    {
        Order order = new Order();

        order.setId(UUID.randomUUID());
        order.setUserId(request.getUserId());
        order.setProductId(request.getProductId());
        order.setQuantity(request.getQuantity());
        order.setAmount(Double.valueOf(request.getAmount()));

        order.setStatus(OrderStatus.PENDING_PAYMENT);

        order.setCreatedBy("SYSTEM");
        order.setUpdatedBy("SYSTEM");

        order.setCreatedAt(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());

        return orderRepository.save(order);

    }

}
