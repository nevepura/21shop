package org.example.order.service;

import org.example.product.entity.ProductEntity;
import org.example.product.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.transaction.support.TransactionTemplate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests that optimistic locking is in place on ProductEntity.
 *
 * Instead of relying on real thread timing (which is non-deterministic with
 * an in-memory H2 database), we simulate a version conflict deterministically:
 *
 *  1. Save a product (version = 0).
 *  2. Load the entity in two separate transactions to get two detached copies,
 *     both at version = 0.
 *  3. Commit the first copy (version bumped to 1 in DB).
 *  4. Try to commit the second copy (still carries version = 0) → conflict.
 */
@SpringBootTest
class OrderServiceConcurrencyTest {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private TransactionTemplate transactionTemplate;

    @Test
    void optimisticLocking_shouldThrowWhenVersionIsStale() {
        // 1. Persist a product so it gets version = 0
        Integer productId = transactionTemplate.execute(status -> {
            ProductEntity p = ProductEntity.builder()
                    .code("PROD-OL")
                    .name("Optimistic Lock Test")
                    .stock(10)
                    .build();
            return productRepository.save(p).getId();
        });

        // 2. Load two detached copies of the same row – both have version = 0
        ProductEntity firstCopy = transactionTemplate.execute(status ->
                productRepository.findById(productId).orElseThrow());

        ProductEntity secondCopy = transactionTemplate.execute(status ->
                productRepository.findById(productId).orElseThrow());

        // 3. Commit the first copy – DB version becomes 1
        transactionTemplate.execute(status -> {
            firstCopy.updateStock(9);
            return productRepository.save(firstCopy);
        });

        // 4. Trying to commit the second copy (version = 0) must fail
        assertThrows(ObjectOptimisticLockingFailureException.class, () ->
                transactionTemplate.execute(status -> {
                    secondCopy.updateStock(8);
                    return productRepository.save(secondCopy);
                })
        );
    }
}
