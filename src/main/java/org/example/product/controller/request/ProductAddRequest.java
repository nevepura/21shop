package org.example.product.controller.request;

import jakarta.validation.Valid;
import lombok.Data;
import org.example.product.dto.ProductDto;

@Data
public class ProductAddRequest {
    @Valid
    private ProductDto productDto;
}

