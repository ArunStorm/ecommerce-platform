package com.arun.ecommerce.order_service.service;

import java.util.UUID;
import java.util.List;

import com.arun.ecommerce.order_service.dto.CreateOrderRequest;
import com.arun.ecommerce.order_service.dto.OrderResponse;
import com.arun.ecommerce.order_service.entity.Order;
import com.arun.ecommerce.order_service.entity.OrderStatus;

public interface OrderService {

    Order createOrder(CreateOrderRequest request);

    OrderResponse getOrderById(UUID id);

    List<OrderResponse> getOrders();

    void updateOrderStatus(UUID orderId, OrderStatus orderStatus);

}
