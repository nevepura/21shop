package org.example.product.service;

import lombok.RequiredArgsConstructor;
import org.example.product.entity.ProductEntity;
import org.example.product.model.Product;
import org.example.product.repository.ProductRepository;
import org.example.utils.MappingUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Product add(Product product) {
        product.setId(null);
        ProductEntity saved = productRepository.save(MappingUtils.toEntity(product));
        return MappingUtils.toModel(saved);
    }

    @Override
    public Page<Product> getAll(Pageable pageable) {
        return productRepository.findAll(pageable)
                .map(MappingUtils::toModel);
    }

    @Override
    public Product findById(Integer id) {
        return productRepository.findById(id)
                .map(MappingUtils::toModel)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + id));
    }

    @Override
    public Product updateStock(Integer productId, int newStock) {
        ProductEntity entity = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productId));

        Product product = MappingUtils.toModel(entity);
        product.setStock(newStock);

        return MappingUtils.toModel(productRepository.save(MappingUtils.toEntity(product)));
    }
}
