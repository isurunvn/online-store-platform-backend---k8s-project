package com.onlinestore.orderservice.service;

import com.onlinestore.orderservice.dto.CreateOrderRequest;
import com.onlinestore.orderservice.dto.OrderDTO;

import java.util.List;

public interface OrderService {
    OrderDTO createOrder(String userId, CreateOrderRequest request);
    List<OrderDTO> getUserOrders(String userId);
    OrderDTO getOrderById(Long id, String userId);
    OrderDTO cancelOrder(Long id, String userId);
    List<OrderDTO> getAllOrders();
    OrderDTO updateStatus(Long id, com.onlinestore.orderservice.entity.OrderStatus status);
}
