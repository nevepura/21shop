package org.example.service;

import org.example.entity.OrderEntity;
import org.example.entity.ProductEntity;
import org.example.model.Order;
import org.example.model.OrderStatus;
import org.example.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private org.example.repository.ProductRepository productRepository;

    @InjectMocks
    private OrderService orderService;

    private OrderEntity orderEntity;

    @BeforeEach
    void setUp() {
        orderEntity = new OrderEntity();
        orderEntity.setId(1);
        orderEntity.setClientId(10);
        orderEntity.setProductId(20);
        orderEntity.setQuantity(3);
        orderEntity.setStatus(OrderStatus.STARTED);
    }

    @Test
    void save_shouldReturnOrderWithStatusStarted() {
        ProductEntity product = new ProductEntity();
        product.setId(20);
        product.setStock(10);

        Order order = new Order();
        order.setClientId(10);
        order.setProductId(20);
        order.setQuantity(3);

        when(productRepository.findById(20)).thenReturn(java.util.Optional.of(product));
        when(orderRepository.save(any(OrderEntity.class))).thenReturn(orderEntity);

        Order result = orderService.save(order);

        assertNotNull(result);
        assertEquals(OrderStatus.STARTED, result.getStatus());
        assertEquals(1, result.getId());
        assertEquals(10, result.getClientId());
        assertEquals(20, result.getProductId());
        assertEquals(3, result.getQuantity());
    }

    @Test
    void getAll_shouldReturnMappedOrderList() {
        Pageable pageable = PageRequest.of(0, 10);
        when(orderRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(orderEntity)));

        Page<Order> result = orderService.getAll(pageable);

        assertEquals(1, result.getTotalElements());
        Order returned = result.getContent().get(0);
        assertEquals(1, returned.getId());
        assertEquals(10, returned.getClientId());
        assertEquals(20, returned.getProductId());
        assertEquals(3, returned.getQuantity());
        verify(orderRepository, times(1)).findAll(pageable);
    }

    @Test
    void getAll_shouldReturnEmptyListWhenNoOrders() {
        Pageable pageable = PageRequest.of(0, 10);
        when(orderRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of()));

        Page<Order> result = orderService.getAll(pageable);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}
