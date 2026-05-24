package org.example.product.dto;

import lombok.Data;

@Data
public class ProductDto {
    private Integer id;
    private String code;
    private String name;
    private Integer stock;
}

