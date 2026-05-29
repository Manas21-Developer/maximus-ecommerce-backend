package com.maximus.ecommerce.service;

import com.maximus.ecommerce.dto.OrderRequest;
import com.maximus.ecommerce.dto.OrderResponse;

public interface OrderService {
    OrderResponse placeOrder(OrderRequest request);
}