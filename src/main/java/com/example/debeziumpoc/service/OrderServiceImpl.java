package com.example.debeziumpoc.service;

import com.example.debeziumpoc.dto.OrderDto;
import com.example.debeziumpoc.entity.EventOutbox;
import com.example.debeziumpoc.entity.Order;
import com.example.debeziumpoc.enums.OrderStatus;
import com.example.debeziumpoc.repository.EventOutboxRepository;
import com.example.debeziumpoc.repository.OrderRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService{
    private final OrderRepository orderRepository;
    private final ObjectMapper objectMapper;
    private final EventOutboxRepository eventOutboxRepository;
    private final EventOutboxService eventOutboxService;

    public OrderServiceImpl(OrderRepository orderRepository, ObjectMapper objectMapper, EventOutboxRepository eventOutboxRepository, EventOutboxService eventOutboxService) {
        this.orderRepository = orderRepository;
        this.objectMapper = objectMapper;
        this.eventOutboxRepository = eventOutboxRepository;
        this.eventOutboxService = eventOutboxService;
    }

    @Override
    public void createOrder(OrderDto orderDto) throws Exception {
        Order order = new Order();
        order.setCustomerId(orderDto.getCustomerId());
        order.setProductId(orderDto.getProductId());
        order.setQuantity(orderDto.getQuantity());
        order.setStatus(OrderStatus.CREATED);

        orderRepository.save(order);

        eventOutboxService.saveEvent("Order", 1L, "OrderCreated", order);

    }

    @Override
    public void updateOrderStatus(Long orderId, int status) throws Exception {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new Exception("Order not found"));
        order.setStatus(OrderStatus.getOrderStatusById(status));
        orderRepository.save(order);

        eventOutboxService.saveEvent("Order", 1L, "OrderUpdated", order);
    }
}
