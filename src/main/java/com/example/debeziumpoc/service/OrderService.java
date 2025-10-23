package com.example.debeziumpoc.service;

import com.example.debeziumpoc.dto.OrderDto;
import com.example.debeziumpoc.entity.Order;
import com.example.debeziumpoc.enums.OrderStatus;

public interface OrderService {
    void createOrder(OrderDto orderDto) throws Exception;
    void updateOrderStatus(Long orderId, int status) throws Exception;
}