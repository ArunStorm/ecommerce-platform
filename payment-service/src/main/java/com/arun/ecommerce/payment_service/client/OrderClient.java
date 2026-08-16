package com.arun.ecommerce.payment_service.client;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import com.arun.ecommerce.payment_service.dto.OrderResponse;
import com.arun.ecommerce.payment_service.dto.UpdateOrderStatusRequest;
import com.arun.ecommerce.payment_service.exception.OrderServiceUnavailableException;

@Component
public class OrderClient {
    
    private String orderServiceBaseUrl;

    private final RestClient restClient;

    public OrderClient(RestClient restClient, @Value("${order.service.base-url}") String orderServiceBaseUrl) 
    {
        this.restClient = restClient;
        this.orderServiceBaseUrl =  orderServiceBaseUrl;
    }

    public OrderResponse getOrderById(UUID orderId) 
    {
        try 
        {
            return restClient
                    .get()
                    .uri(orderServiceBaseUrl + "/orders/{id}", orderId)
                    .retrieve()
                    .body(OrderResponse.class);
        }
        catch (RestClientException e) 
        {
            throw new OrderServiceUnavailableException("Failed to fetch order details for orderId: " + orderId);
        }        
    }

    public void updateOrderStatus(UUID orderId, UpdateOrderStatusRequest request)
    {
        restClient.put()
                  .uri(orderServiceBaseUrl+"/orders/{id}/status",orderId)
                  .body(request)
                  .retrieve()
                  .toBodilessEntity();
    }

}
