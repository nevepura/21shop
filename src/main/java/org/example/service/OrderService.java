package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.entity.OrderEntity;
import org.example.entity.ProductEntity;
import org.example.exception.InsufficientStockException;
import org.example.model.Order;
import org.example.model.OrderStatus;
import org.example.repository.OrderRepository;
import org.example.repository.ProductRepository;
import org.example.utils.MappingUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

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
        return orderRepository.findAll(pageable)
                .map(MappingUtils::toModel);
    }
}
