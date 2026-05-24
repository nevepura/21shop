package org.example.order.controller.request;

import jakarta.validation.Valid;
import lombok.Data;
import org.example.order.dto.OrderDto;

@Data
public class OrderUpdateRequest {
    @Valid
    private OrderDto orderDto;
}

