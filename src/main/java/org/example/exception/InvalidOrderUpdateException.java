package org.example.exception;

public class InvalidOrderUpdateException extends RuntimeException {
    public InvalidOrderUpdateException(Integer orderId, String currentStatus) {
        super("Order " + orderId + " cannot be updated because its status is: " + currentStatus);
    }
}

