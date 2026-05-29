package com.maximus.ecommerce.controller;

import com.maximus.ecommerce.dto.OrderRequest;
import com.maximus.ecommerce.dto.OrderResponse;
import com.maximus.ecommerce.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders") // Base URL for orders
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // API to place a new order
    // URL: POST http://localhost:8080/api/orders
    @PostMapping
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest request) {
        OrderResponse response = orderService.placeOrder(request);
        return ResponseEntity.ok(response);
    }
}