package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.entity.ProductEntity;
import org.example.model.Product;
import org.example.repository.ProductRepository;
import org.example.utils.MappingUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product save(Product product) {
        ProductEntity saved = productRepository.save(MappingUtils.toEntity(product));
        product.setId(saved.getId());
        return product;
    }

    public List<Product> getAll() {
        return productRepository.findAll().stream()
                .map(MappingUtils::toModel)
                .toList();
    }
}
