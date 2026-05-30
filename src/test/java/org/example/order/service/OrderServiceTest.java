package org.example.order.service;

import org.example.order.entity.OrderEntity;
import org.example.product.entity.ProductEntity;
import org.example.product.model.Product;
import org.example.product.service.ProductService;
import org.example.exception.InvalidOrderUpdateException;
import org.example.order.model.Order;
import org.example.order.model.OrderStatus;
import org.example.order.repository.OrderRepository;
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
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ProductService productService;

    @InjectMocks
    private OrderServiceImpl orderService;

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
        Product product = new Product();
        product.setId(20);
        product.setStock(10);

        Order order = new Order();
        order.setClientId(10);
        order.setProductId(20);
        order.setQuantity(3);

        when(productService.findById(20)).thenReturn(product);
        when(productService.updateStock(eq(20), anyInt())).thenReturn(product);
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
        when(orderRepository.findAllByDeletedAtIsNull(pageable)).thenReturn(new PageImpl<>(List.of(orderEntity)));

        Page<Order> result = orderService.getAll(pageable);

        assertEquals(1, result.getTotalElements());
        Order returned = result.getContent().get(0);
        assertEquals(1, returned.getId());
        assertEquals(10, returned.getClientId());
        assertEquals(20, returned.getProductId());
        assertEquals(3, returned.getQuantity());
        verify(orderRepository, times(1)).findAllByDeletedAtIsNull(pageable);
    }

    @Test
    void getAll_shouldReturnEmptyListWhenNoOrders() {
        Pageable pageable = PageRequest.of(0, 10);
        when(orderRepository.findAllByDeletedAtIsNull(pageable)).thenReturn(new PageImpl<>(List.of()));

        Page<Order> result = orderService.getAll(pageable);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void update_shouldUpdateFieldsAndReturnUpdatedOrder() {
        int reqOrderId = 1;
        int reqQuantity = 5;

        Order updateRequest = new Order();
        updateRequest.setId(reqOrderId);
        updateRequest.setQuantity(reqQuantity);
        updateRequest.setStatus(OrderStatus.COMPLETED);

        OrderEntity updatedEntity = new OrderEntity();
        updatedEntity.setId(1);
        updatedEntity.setClientId(10);
        updatedEntity.setProductId(20);
        updatedEntity.setQuantity(5);
        updatedEntity.setStatus(OrderStatus.COMPLETED);

        when(orderRepository.findById(reqOrderId)).thenReturn(Optional.of(orderEntity));
        when(orderRepository.save(any(OrderEntity.class))).thenReturn(updatedEntity);

        Order result = orderService.update(1, updateRequest);

        assertNotNull(result);
        assertEquals(OrderStatus.COMPLETED, result.getStatus());
        assertEquals(reqOrderId, result.getId());
        assertEquals(reqQuantity, result.getQuantity());

        verify(orderRepository, times(1)).save(any(OrderEntity.class));
    }

    @Test
    void update_shouldThrowWhenOrderIsAlreadyCompleted() {
        orderEntity.setStatus(OrderStatus.COMPLETED);

        Order updateRequest = new Order();
        updateRequest.setStatus(OrderStatus.COMPLETED);

        when(orderRepository.findById(1)).thenReturn(Optional.of(orderEntity));

        assertThrows(InvalidOrderUpdateException.class, () -> orderService.update(1, updateRequest));
        verify(orderRepository, never()).save(any());
    }

    @Test
    void delete_shouldSoftDeleteBySettingDeletedAt() {
        when(orderRepository.findById(1)).thenReturn(Optional.of(orderEntity));
        when(orderRepository.save(any(OrderEntity.class))).thenReturn(orderEntity);

        orderService.delete(1);

        verify(orderRepository).save(argThat(entity -> entity.getDeletedAt() != null));
        verify(orderRepository, never()).delete(any()); // guard against hard deletion
    }

    @Test
    void delete_shouldThrowWhenOrderNotFound() {
        when(orderRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> orderService.delete(99));
        verify(orderRepository, never()).save(any());
    }

    @Test
    void delete_shouldThrowWhenOrderIsCompleted() {
        orderEntity.setStatus(OrderStatus.COMPLETED);
        when(orderRepository.findById(1)).thenReturn(Optional.of(orderEntity));

        assertThrows(InvalidOrderUpdateException.class, () -> orderService.delete(1));
        verify(orderRepository, never()).save(any());
    }
}
