package org.example.model;

import lombok.Data;

@Data
public class Order {
    private Integer id;
    private Integer clientId;
    private Integer productId;
    private Integer quantity;
    private OrderStatus status;
}
