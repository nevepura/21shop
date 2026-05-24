package org.example.controller.response;

import lombok.Data;
import org.example.dto.OrderDto;

import java.util.List;

@Data
public class OrderGetAllResponse {
    private List<OrderDto> orders;
}

