package com.example.debeziumpoc.service;

import com.example.debeziumpoc.entity.EventOutbox;
import com.example.debeziumpoc.entity.Order;
import com.example.debeziumpoc.repository.EventOutboxRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.antlr.v4.runtime.misc.LogManager;
import org.springframework.stereotype.Service;

@Service
public class EventOutboxServiceimpl implements EventOutboxService{
    private final ObjectMapper objectMapper;
    private final EventOutboxRepository eventOutboxRepository;

    public EventOutboxServiceimpl(ObjectMapper objectMapper, EventOutboxRepository eventOutboxRepository) {
        this.objectMapper = objectMapper;
        this.eventOutboxRepository = eventOutboxRepository;
    }

    @Override
    public void saveEvent(String aggregateType, Long aggregateId, String eventType, Order order) {
        EventOutbox eventOutbox = new EventOutbox();
        eventOutbox.setAggregateType("Order");
        eventOutbox.setAggregateId(1L);
        eventOutbox.setEventType("OrderCreated");
        JsonNode eventData = objectMapper.valueToTree(order);
        eventOutbox.setPayload(eventData);

        eventOutboxRepository.save(eventOutbox);
    }
}
