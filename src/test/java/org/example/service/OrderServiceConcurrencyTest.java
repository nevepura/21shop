package org.example.service;

import org.example.entity.ProductEntity;
import org.example.model.Order;
import org.example.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.orm.ObjectOptimisticLockingFailureException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class OrderServiceConcurrencyTest {

    @Autowired
    private OrderService orderService;

    @Autowired
    private ProductRepository productRepository;

    private Integer productId;

    @BeforeEach
    void setUp() {
        ProductEntity product = new ProductEntity();
        product.setCode("PROD-1");
        product.setName("Test Product");
        product.setStock(10);
        productId = productRepository.save(product).getId();
    }

    @Test
    void save_concurrentOrders_shouldTriggerOptimisticLockingOnConflict() throws InterruptedException {
        int threadCount = 6;
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        CountDownLatch startLatch = new CountDownLatch(1); // holds all threads until released together
        List<Future<Void>> futures = new ArrayList<>();

        for (int i = 0; i < threadCount; i++) {
            futures.add(executor.submit(() -> {
                startLatch.await(); // all threads wait here until released simultaneously
                Order order = new Order();
                order.setClientId(1);
                order.setProductId(productId);
                order.setQuantity(1);
                orderService.save(order);
                return null;
            }));
        }

        startLatch.countDown(); // release all threads at once
        executor.shutdown();

        List<Throwable> errors = new ArrayList<>();
        for (Future<Void> future : futures) {
            try {
                future.get();
            } catch (Exception e) {
                errors.add(e.getCause());
            }
        }

        long conflicts = errors.stream()
                .filter(e -> e instanceof ObjectOptimisticLockingFailureException)
                .count();

        System.out.println("Total errors: " + errors.size() + ", conflicts: " + conflicts);
        assertTrue(conflicts > 0, "Expected at least one optimistic locking conflict under concurrent load");
    }
}

