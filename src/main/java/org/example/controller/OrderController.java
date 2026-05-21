package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.OrderDto;
import org.example.model.Order;
import org.example.service.OrderService;
import org.example.utils.MappingUtils;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderDto add(@RequestBody OrderDto orderDto) {
        Order saved = orderService.save(MappingUtils.toModel(orderDto));
        return MappingUtils.toDto(saved);
    }

    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<OrderDto> getAll() {
        return orderService.getAll().stream()
                .map(MappingUtils::toDto)
                .toList();
    }
}

