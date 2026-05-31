package org.example.order.controller.request;

import jakarta.validation.Valid;
import lombok.Data;
import lombok.NonNull;
import org.example.order.model.OrderStatus;

@Data
public class OrderUpdateRequest {
    @NonNull
    private OrderStatus status;
}
