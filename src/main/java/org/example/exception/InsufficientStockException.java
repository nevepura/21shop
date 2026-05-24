package org.example.exception;

public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(Integer productId, Integer stock, Integer quantity) {
        super("Insufficient stock for product id " + productId +
              ": available=" + stock + ", requested=" + quantity);
    }
}

