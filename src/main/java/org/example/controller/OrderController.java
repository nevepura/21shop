package org.example.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.controller.request.OrderAddRequest;
import org.example.controller.request.OrderUpdateRequest;
import org.example.controller.response.OrderAddResponse;
import org.example.controller.response.OrderUpdateResponse;
import org.example.controller.response.OrderGetAllResponse;
import org.example.model.Order;
import org.example.service.OrderService;
import org.example.utils.MappingUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderAddResponse> add(@Valid @RequestBody OrderAddRequest request) {
        Order saved = orderService.save(MappingUtils.toModel(request.getOrderDto()));
        OrderAddResponse response = new OrderAddResponse();
        response.setOrderDto(MappingUtils.toDto(saved));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<OrderGetAllResponse> getAll(Pageable pageable) {
        Page<Order> pageResult = orderService.getAll(pageable);
        OrderGetAllResponse response = new OrderGetAllResponse();
        response.setOrders(pageResult.stream().map(MappingUtils::toDto).toList());
        response.setCurrentPage(pageResult.getNumber());
        response.setTotalItems(pageResult.getTotalElements());
        response.setTotalPages(pageResult.getTotalPages());
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<OrderUpdateResponse> update(@PathVariable Integer id, @Valid @RequestBody OrderUpdateRequest request) {
        Order updated = orderService.update(id, MappingUtils.toModel(request.getOrderDto()));
        OrderUpdateResponse response = new OrderUpdateResponse();
        response.setOrderDto(MappingUtils.toDto(updated));
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        orderService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
