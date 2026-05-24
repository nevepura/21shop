package org.example.controller.request;

import jakarta.validation.Valid;
import lombok.Data;
import org.example.dto.ProductDto;

@Data
public class ProductAddRequest {
    @Valid
    private ProductDto productDto;
}

