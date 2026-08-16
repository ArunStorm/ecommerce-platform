package com.arun.ecommerce.order_service.dto;

import com.arun.ecommerce.order_service.entity.OrderStatus;

import lombok.Data;

@Data
public class UpdateOrderStatusRequest {

    public OrderStatus orderStatus;

}
