package com.arun.ecommerce.order_service.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.arun.ecommerce.order_service.dto.CreateOrderRequest;
import com.arun.ecommerce.order_service.dto.OrderResponse;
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
    public OrderResponse getOrderById(UUID id) 
    {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->new OrderNotFoundException("Order not found"));

        OrderResponse response = new OrderResponse();
        response.setOrderId(order.getId());
        response.setAmount(order.getAmount());
        response.setStatus(order.getStatus());

        return response;
    }

    @Override
    public List<OrderResponse> getOrders()
    {
        return orderRepository.findAll()
                .stream()
                .map(order -> {
                    OrderResponse response = new OrderResponse();
                    response.setOrderId(order.getId());
                    response.setAmount(order.getAmount());
                    response.setStatus(order.getStatus());
                    return response;
                })
                .toList();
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

    @Override
    public void updateOrderStatus(UUID orderId, OrderStatus orderStatus) 
    {
        Order order = orderRepository.findById(orderId)
                            .orElseThrow( ()-> new OrderNotFoundException("Order not found"+orderId));
                            
        order.setStatus(orderStatus);
        
        orderRepository.save(order);
    }

}
