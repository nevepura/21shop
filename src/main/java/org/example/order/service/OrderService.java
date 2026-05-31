package org.example.order.service;

import org.example.order.model.Order;
import org.example.order.model.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {
    Order add(Order order);
    Page<Order> getAll(Pageable pageable);
    Order updateStatus(Integer id, OrderStatus status);
    void delete(Integer id);
}

