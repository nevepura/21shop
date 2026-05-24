package org.example.controller.request;

import jakarta.validation.Valid;
import lombok.Data;
import org.example.dto.OrderDto;

@Data
public class OrderUpdateRequest {
    @Valid
    private OrderDto orderDto;
}

