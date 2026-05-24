package org.example.product.controller;

import lombok.RequiredArgsConstructor;
import org.example.product.controller.request.ProductAddRequest;
import org.example.product.controller.response.ProductAddResponse;
import org.example.product.controller.response.ProductGetAllResponse;
import org.example.product.model.Product;
import org.example.product.service.ProductService;
import org.example.utils.MappingUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping()
    public ResponseEntity<ProductAddResponse> add(@RequestBody ProductAddRequest request) {
        Product saved = productService.save(MappingUtils.toModel(request.getProductDto()));
        ProductAddResponse response = new ProductAddResponse();
        response.setProductDto(MappingUtils.toDto(saved));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping()
    public ResponseEntity<ProductGetAllResponse> getAll(Pageable pageable) {
        Page<Product> pageResult = productService.getAll(pageable);
        ProductGetAllResponse response = new ProductGetAllResponse();
        response.setProducts(pageResult.stream().map(MappingUtils::toDto).toList());
        response.setCurrentPage(pageResult.getNumber());
        response.setTotalItems(pageResult.getTotalElements());
        response.setTotalPages(pageResult.getTotalPages());
        return ResponseEntity.ok(response);
    }
}
