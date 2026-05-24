package org.example.controller.response;

import lombok.Data;
import org.example.dto.ProductDto;

import java.util.List;

@Data
public class ProductGetAllResponse {
    private List<ProductDto> products;
}

