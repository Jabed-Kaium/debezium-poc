package com.example.debeziumpoc.dto;

import com.example.debeziumpoc.enums.OrderStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class OrderDto {
    private Long customerId;
    private Long productId;
    private Integer quantity;
}