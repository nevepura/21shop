package org.example.service;

import org.example.entity.OrderEntity;
import org.example.model.Order;
import org.example.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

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
    }

    @Test
    void getAll_shouldReturnMappedOrderList() {
        when(orderRepository.findAll()).thenReturn(List.of(orderEntity));

        List<Order> result = orderService.getAll();

        assertEquals(1, result.size());
        Order returned = result.get(0);
        assertEquals(1, returned.getId());
        assertEquals(10, returned.getClientId());
        assertEquals(20, returned.getProductId());
        assertEquals(3, returned.getQuantity());
        verify(orderRepository, times(1)).findAll();
    }

    @Test
    void getAll_shouldReturnEmptyListWhenNoOrders() {
        when(orderRepository.findAll()).thenReturn(List.of());

        List<Order> result = orderService.getAll();

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}

