package org.example.dto;

import lombok.Data;

@Data
public class OrderDto {
    private Integer id;
    private Integer clientId;
    private Integer productId;
    private Integer quantity;
}

