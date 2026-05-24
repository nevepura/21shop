package org.example.product.service;

import org.example.product.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductService {
    Product save(Product product);
    Page<Product> getAll(Pageable pageable);
}

