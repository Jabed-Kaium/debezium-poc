package com.example.debeziumpoc.enums;

import lombok.Getter;

@Getter
public enum OrderStatus {
    CREATED(1, "CREATED"),
    CONFIRMED(2, "CONFIRMED"),
    SHIPPED(3, "SHIPPED"),
    CANCELLED(4, "CANCELLED");

    private final int id;
    private final String value;


    OrderStatus(int id, String value) {
        this.id = id;
        this.value = value;
    }

    public static OrderStatus getOrderStatusById(int id) {
        for (OrderStatus orderStatus : OrderStatus.values()) {
            if (orderStatus.id == id) {
                return orderStatus;
            }
        }
        return null;
    }
}
