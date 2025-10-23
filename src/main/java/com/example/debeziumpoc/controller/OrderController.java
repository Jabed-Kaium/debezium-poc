package com.example.debeziumpoc.controller;

import com.example.debeziumpoc.dto.OrderDto;
import com.example.debeziumpoc.entity.Order;
import com.example.debeziumpoc.enums.OrderStatus;
import com.example.debeziumpoc.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody OrderDto orderDto) throws Exception {
        orderService.createOrder(orderDto);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/{status}")
    public ResponseEntity<?> updateStatus(
            @PathVariable Long id,
            @PathVariable int status
    ) throws Exception {
        orderService.updateOrderStatus(id, status);
        return ResponseEntity.ok().build();
    }
}
