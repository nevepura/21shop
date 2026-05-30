package org.example.product.dto;

import lombok.Builder;

@Builder
public record ProductDto(
        Integer id,
        String code,
        String name,
        Integer stock
) {}
