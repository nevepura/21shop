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
        client.setId(dto.getId());
        client.setName(dto.getName());
        client.setSurname(dto.getSurname());
        client.setBirthDate(dto.getBirthDate());
        client.setFiscalCode(dto.getFiscalCode());
        client.setEmail(dto.getEmail());
        return client;
    }

    public static ClientDto toDto(Client client) {
        ClientDto dto = new ClientDto();
        dto.setId(client.getId());
        dto.setName(client.getName());
        dto.setSurname(client.getSurname());
        dto.setBirthDate(client.getBirthDate());
        dto.setFiscalCode(client.getFiscalCode());
        dto.setEmail(client.getEmail());
        return dto;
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
        ClientEntity entity = new ClientEntity();
        entity.setName(client.getName());
        entity.setSurname(client.getSurname());
        entity.setBirthDate(client.getBirthDate());
        entity.setFiscalCode(client.getFiscalCode());
        entity.setEmail(client.getEmail());
        return entity;
    }

    // Product
    public static Product toModel(ProductDto dto) {
        Product product = new Product();
        product.setId(dto.getId());
        product.setCode(dto.getCode());
        product.setName(dto.getName());
        product.setStock(dto.getStock());
        return product;
    }

    public static ProductDto toDto(Product product) {
        ProductDto dto = new ProductDto();
        dto.setId(product.getId());
        dto.setCode(product.getCode());
        dto.setName(product.getName());
        dto.setStock(product.getStock());
        return dto;
    }

    public static Product toModel(ProductEntity entity) {
        Product product = new Product();
        product.setId(entity.getId());
        product.setCode(entity.getCode());
        product.setName(entity.getName());
        product.setStock(entity.getStock());
        return product;
    }

    public static ProductEntity toEntity(Product product) {
        ProductEntity entity = new ProductEntity();
        entity.setCode(product.getCode());
        entity.setName(product.getName());
        entity.setStock(product.getStock());
        return entity;
    }

    // Order
    public static Order toModel(OrderDto dto) {
        Order order = new Order();
        order.setId(dto.getId());
        order.setClientId(dto.getClientId());
        order.setProductId(dto.getProductId());
        order.setQuantity(dto.getQuantity());
        order.setStatus(dto.getStatus());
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
        OrderDto dto = new OrderDto();
        dto.setId(order.getId());
        dto.setClientId(order.getClientId());
        dto.setProductId(order.getProductId());
        dto.setQuantity(order.getQuantity());
        dto.setStatus(order.getStatus());
        return dto;
    }

    public static OrderEntity toEntity(Order order) {
        OrderEntity entity = new OrderEntity();
        entity.setClientId(order.getClientId());
        entity.setProductId(order.getProductId());
        entity.setQuantity(order.getQuantity());
        entity.setStatus(order.getStatus());
        entity.setDeletedAt(order.getDeletedAt());
        return entity;
    }
}
