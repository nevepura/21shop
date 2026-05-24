package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.entity.OrderEntity;
import org.example.entity.ProductEntity;
import org.example.exception.InsufficientStockException;
import org.example.exception.InvalidOrderUpdateException;
import org.example.model.Order;
import org.example.model.OrderStatus;
import org.example.repository.OrderRepository;
import org.example.repository.ProductRepository;
import org.example.utils.MappingUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Transactional
    public Order save(Order order) {
        ProductEntity product = productRepository.findById(order.getProductId())
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + order.getProductId()));

        if (product.getStock() < order.getQuantity()) {
            throw new InsufficientStockException(order.getProductId(), product.getStock(), order.getQuantity());
        }

        OrderEntity entity = MappingUtils.toEntity(order);
        entity.setStatus(OrderStatus.STARTED);

        OrderEntity saved = orderRepository.save(entity);

        product.setStock(product.getStock() - order.getQuantity());
        productRepository.save(product);

        return MappingUtils.toModel(saved);
    }

    public Page<Order> getAll(Pageable pageable) {
        return orderRepository.findAllByDeletedAtIsNull(pageable)
                .map(MappingUtils::toModel);
    }

    public Order update(Integer id, Order order) {
        OrderEntity entity = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));

        if (entity.getStatus() == OrderStatus.COMPLETED) {
            throw new InvalidOrderUpdateException(id, entity.getStatus().name());
        }

        if (order.getClientId() != null) entity.setClientId(order.getClientId());
        if (order.getProductId() != null) entity.setProductId(order.getProductId());
        if (order.getQuantity() != null) entity.setQuantity(order.getQuantity());
        if (order.getStatus() != null) entity.setStatus(order.getStatus());

        return MappingUtils.toModel(orderRepository.save(entity));
    }

    public void delete(Integer id) {
        OrderEntity entity = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));

        if (entity.getStatus() == OrderStatus.COMPLETED) {
            throw new InvalidOrderUpdateException(id, entity.getStatus().name());
        }

        entity.setDeletedAt(LocalDateTime.now());
        orderRepository.save(entity);
    }
}
