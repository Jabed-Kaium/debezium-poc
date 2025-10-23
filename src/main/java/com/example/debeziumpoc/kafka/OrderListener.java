package com.example.debeziumpoc.kafka;

import com.example.debeziumpoc.entity.Order;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class OrderListener {

    private final ObjectMapper objectMapper;

    public OrderListener(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "debezium.public.orders", groupId = "order-listener-group")
    public void listen(String message) throws JsonProcessingException {
        // Process the message (JSON string)
        log.info("Received raw message: {}", message);
        // You can use Jackson or Gson to parse and extract the payload if needed
        if (message.contains("\"after\"")) {
            String json = objectMapper.readTree(message).get("after").toString();
            log.info("Received json 'after': {}", json);
            Order order = objectMapper.readValue(json, Order.class);        // NEED TO SOLVE PARSING ISSUE
            log.info("Received order from 'after': {}", order);
        }
    }
}
