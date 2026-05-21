package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.entity.OrderEntity;
import org.example.model.Order;
import org.example.repository.OrderRepository;
import org.example.utils.MappingUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public Order save(Order order) {
        OrderEntity saved = orderRepository.save(MappingUtils.toEntity(order));
        order.setId(saved.getId());
        return order;
    }

    public List<Order> getAll() {
        return orderRepository.findAll().stream()
                .map(MappingUtils::toModel)
                .toList();
    }
}

