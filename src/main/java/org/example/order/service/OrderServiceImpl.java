package org.example.order.service;

import lombok.RequiredArgsConstructor;
import org.example.order.entity.OrderEntity;
import org.example.exception.InsufficientStockException;
import org.example.exception.InvalidOrderUpdateException;
import org.example.order.model.Order;
import org.example.order.model.OrderStatus;
import org.example.order.repository.OrderRepository;
import org.example.product.model.Product;
import org.example.product.service.ProductService;
import org.example.utils.MappingUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductService productService;

    @Override
    @Transactional
    public Order add(Order order) {
        Product product = productService.findById(order.getProductId());

        if (product.getStock() < order.getQuantity()) {
            throw new InsufficientStockException(order.getProductId(), product.getStock(), order.getQuantity());
        }

        order.setId(null);
        order.setStatus(OrderStatus.STARTED);

        OrderEntity entity = MappingUtils.toEntity(order);
        OrderEntity saved = orderRepository.save(entity);

        productService.updateStock(product.getId(), product.getStock() - order.getQuantity());
//        try{
//            Thread.sleep(5000);
//        }catch (Exception e){}
        return MappingUtils.toModel(saved);
    }

    @Override
    public Page<Order> getAll(Pageable pageable) {
        return orderRepository.findAllByDeletedAtIsNull(pageable)
                .map(MappingUtils::toModel);
    }

    private Order findById(Integer id){
        var x =  orderRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));
        return MappingUtils.toModel(x);
    }

    @Override
    public Order updateStatus(Integer id, OrderStatus status) {
        Order order = findById(id);

        if (order.getDeletedAt() != null) {
            throw new InvalidOrderUpdateException(id, "DELETED");
        }

        if (order.getStatus() == OrderStatus.COMPLETED ) {
            throw new InvalidOrderUpdateException(id, order.getStatus().name());
        }

        if (status != null) order.setStatus(status);

        OrderEntity updatedEntity = orderRepository.save(MappingUtils.toEntity(order));

        return MappingUtils.toModel(updatedEntity);
    }

    @Override
    public void delete(Integer id) {
        OrderEntity entity = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));

        if (entity.getDeletedAt() != null) {
            throw new InvalidOrderUpdateException(id, "DELETED");
        }

        if (entity.getStatus() == OrderStatus.COMPLETED) {
            throw new InvalidOrderUpdateException(id, entity.getStatus().name());
        }

        Order order = MappingUtils.toModel(entity);
        order.setDeletedAt(LocalDateTime.now());

        orderRepository.save(MappingUtils.toEntity(order));
    }
}
