package com.arun.ecommerce.order_service.service;

import java.util.UUID;

import com.arun.ecommerce.order_service.dto.CreateOrderRequest;
import com.arun.ecommerce.order_service.entity.Order;

public interface OrderService {

    Order createOrder(CreateOrderRequest request);

    Order getOrderById(UUID id);

}
