package org.example.product.service;

import org.example.product.entity.ProductEntity;
import org.example.product.model.Product;
import org.example.product.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    private Product product;
    private ProductEntity productEntity;

    @BeforeEach
    void setUp() {
        product = new Product();
        product.setCode("PROD-001");
        product.setName("Laptop");
        product.setStock(10);

        productEntity = new ProductEntity();
        productEntity.setId(1);
        productEntity.setCode("PROD-001");
        productEntity.setName("Laptop");
        productEntity.setStock(10);
    }

    @Test
    void save_shouldReturnProductWithGeneratedId() {
        when(productRepository.save(any(ProductEntity.class))).thenReturn(productEntity);

        Product result = productService.save(product);

        assertNotNull(result);
        assertEquals(1, result.getId());
        assertEquals("PROD-001", result.getCode());
        assertEquals("Laptop", result.getName());
        assertEquals(10, result.getStock());
        verify(productRepository, times(1)).save(any(ProductEntity.class));
    }

    @Test
    void save_shouldMapAllFieldsToEntity() {
        when(productRepository.save(any(ProductEntity.class))).thenReturn(productEntity);

        productService.save(product);

        verify(productRepository).save(argThat(entity ->
                "PROD-001".equals(entity.getCode()) &&
                "Laptop".equals(entity.getName()) &&
                10 == entity.getStock()
        ));
    }

    @Test
    void getAll_shouldReturnMappedProductList() {
        Pageable pageable = PageRequest.of(0, 10);
        when(productRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(productEntity)));

        Page<Product> result = productService.getAll(pageable);

        assertEquals(1, result.getTotalElements());
        Product returned = result.getContent().get(0);
        assertEquals(1, returned.getId());
        assertEquals("PROD-001", returned.getCode());
        assertEquals("Laptop", returned.getName());
        assertEquals(10, returned.getStock());
        verify(productRepository, times(1)).findAll(pageable);
    }

    @Test
    void getAll_shouldReturnEmptyListWhenNoProducts() {
        Pageable pageable = PageRequest.of(0, 10);
        when(productRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of()));

        Page<Product> result = productService.getAll(pageable);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}
