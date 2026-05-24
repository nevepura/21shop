package org.example.order.model;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Order {
    private Integer id;
    private Integer clientId;
    private Integer productId;
    private Integer quantity;
    private OrderStatus status;
    private LocalDateTime deletedAt;
}
