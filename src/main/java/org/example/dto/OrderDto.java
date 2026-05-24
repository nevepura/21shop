package org.example.dto;


import jakarta.validation.constraints.Positive;
import lombok.Data;
import org.example.model.OrderStatus;

@Data
public class OrderDto {
    private Integer id;
    private Integer clientId;
    private Integer productId;
    @Positive(message = "Quantity must be a positive integer")
    private Integer quantity;
    private OrderStatus status;
}
