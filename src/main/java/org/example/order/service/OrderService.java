package org.example.order.service;

import org.example.order.model.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {
    Order save(Order order);
    Page<Order> getAll(Pageable pageable);
    Order update(Integer id, Order order);
    void delete(Integer id);
}

