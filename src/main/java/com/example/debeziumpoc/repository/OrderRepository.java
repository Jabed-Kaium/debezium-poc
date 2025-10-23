package com.example.debeziumpoc.repository;

import com.example.debeziumpoc.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}