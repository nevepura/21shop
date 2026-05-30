package org.example.order.dto;

import jakarta.validation.constraints.Positive;
import lombok.Builder;
import org.example.order.model.OrderStatus;

@Builder
public record OrderDto(
        Integer id,
        Integer clientId,
        Integer productId,
        @Positive(message = "Quantity must be a positive integer")
        Integer quantity,
        OrderStatus status
) {}
