package org.example.product.model;

import lombok.Data;

@Data
public class Product {
    private Integer id;
    private String code;
    private String name;
    private Integer stock;
    private Long version;
}

