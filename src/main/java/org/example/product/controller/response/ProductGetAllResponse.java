package org.example.product.controller.response;

import lombok.Data;
import org.example.product.dto.ProductDto;

import java.util.List;

@Data
public class ProductGetAllResponse {
    private List<ProductDto> products;
    private int currentPage;
    private long totalItems;
    private int totalPages;
}
