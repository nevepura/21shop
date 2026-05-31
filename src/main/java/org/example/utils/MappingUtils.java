package org.example.utils;

import org.example.client.dto.ClientDto;
import org.example.order.dto.OrderDto;
import org.example.product.dto.ProductDto;
import org.example.client.entity.ClientEntity;
import org.example.order.entity.OrderEntity;
import org.example.product.entity.ProductEntity;
import org.example.client.model.Client;
import org.example.order.model.Order;
import org.example.product.model.Product;

public class MappingUtils {

    // Client
    public static Client toModel(ClientDto dto) {
        Client client = new Client();
        client.setId(dto.id());
        client.setName(dto.name());
        client.setSurname(dto.surname());
        client.setBirthDate(dto.birthDate());
        client.setFiscalCode(dto.fiscalCode());
        client.setEmail(dto.email());
        return client;
    }

    public static ClientDto toDto(Client client) {
        return ClientDto.builder()
                .id(client.getId())
                .name(client.getName())
                .surname(client.getSurname())
                .birthDate(client.getBirthDate())
                .fiscalCode(client.getFiscalCode())
                .email(client.getEmail())
                .build();
    }

    public static Client toModel(ClientEntity entity) {
        Client client = new Client();
        client.setId(entity.getId());
        client.setName(entity.getName());
        client.setSurname(entity.getSurname());
        client.setBirthDate(entity.getBirthDate());
        client.setFiscalCode(entity.getFiscalCode());
        client.setEmail(entity.getEmail());
        return client;
    }

    public static ClientEntity toEntity(Client client) {
        return ClientEntity.builder()
                .id(client.getId())
                .name(client.getName())
                .surname(client.getSurname())
                .birthDate(client.getBirthDate())
                .fiscalCode(client.getFiscalCode())
                .email(client.getEmail())
                .build();
    }

    // Product
    public static Product toModel(ProductDto dto) {
        Product product = new Product();
        product.setId(dto.id());
        product.setCode(dto.code());
        product.setName(dto.name());
        product.setStock(dto.stock());
        return product;
    }

    public static ProductDto toDto(Product product) {
        return ProductDto.builder()
                .id(product.getId())
                .code(product.getCode())
                .name(product.getName())
                .stock(product.getStock())
                .build();
    }

    public static Product toModel(ProductEntity entity) {
        Product product = new Product();
        product.setId(entity.getId());
        product.setCode(entity.getCode());
        product.setName(entity.getName());
        product.setStock(entity.getStock());
        product.setVersion(entity.getVersion());
        return product;
    }

    public static ProductEntity toEntity(Product product) {
        return ProductEntity.builder()
                .id(product.getId())
                .code(product.getCode())
                .name(product.getName())
                .stock(product.getStock())
                .version(product.getVersion())
                .build();
    }

    // Order
    public static Order toModel(OrderDto dto) {
        Order order = new Order();
        order.setId(dto.id());
        order.setClientId(dto.clientId());
        order.setProductId(dto.productId());
        order.setQuantity(dto.quantity());
        order.setStatus(dto.status());
        return order;
    }

    public static Order toModel(OrderEntity entity) {
        Order order = new Order();
        order.setId(entity.getId());
        order.setClientId(entity.getClientId());
        order.setProductId(entity.getProductId());
        order.setQuantity(entity.getQuantity());
        order.setStatus(entity.getStatus());
        order.setDeletedAt(entity.getDeletedAt());
        return order;
    }

    public static OrderDto toDto(Order order) {
        return OrderDto.builder()
                .id(order.getId())
                .clientId(order.getClientId())
                .productId(order.getProductId())
                .quantity(order.getQuantity())
                .status(order.getStatus())
                .build();
    }

    public static OrderEntity toEntity(Order order) {
        return OrderEntity.builder()
                .id(order.getId())
                .clientId(order.getClientId())
                .productId(order.getProductId())
                .quantity(order.getQuantity())
                .status(order.getStatus())
                .deletedAt(order.getDeletedAt())
                .build();
    }
}
