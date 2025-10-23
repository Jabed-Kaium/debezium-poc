package com.example.debeziumpoc.service;

import com.example.debeziumpoc.entity.Order;

public interface EventOutboxService {
    void saveEvent(String aggregateType, Long aggregateId, String eventType, Order order);
}
