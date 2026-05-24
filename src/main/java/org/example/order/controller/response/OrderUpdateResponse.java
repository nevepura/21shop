package org.example.order.controller.response;

import lombok.Data;
import org.example.order.dto.OrderDto;

@Data
public class OrderUpdateResponse {
    private OrderDto orderDto;
}

