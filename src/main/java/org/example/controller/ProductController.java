package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.ProductDto;
import org.example.model.Product;
import org.example.service.ProductService;
import org.example.utils.MappingUtils;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public ProductDto save(@RequestBody ProductDto productDto) {
        Product saved = productService.save(MappingUtils.toModel(productDto));
        return MappingUtils.toDto(saved);
    }

    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<ProductDto> getAll() {
        return productService.getAll().stream()
                .map(MappingUtils::toDto)
                .toList();
    }
}

