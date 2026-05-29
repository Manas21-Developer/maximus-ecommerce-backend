package com.maximus.ecommerce.service.impl;

import com.maximus.ecommerce.dto.*;
import com.maximus.ecommerce.entity.*;
import com.maximus.ecommerce.repository.*;
import com.maximus.ecommerce.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Override
    @Transactional // If anything fails, it rolls back the whole database transaction
    public OrderResponse placeOrder(OrderRequest request) {

        // 1. Find the User
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + request.getUserId()));

        // 2. Create the main Order shell
        Order order = new Order();
        order.setUser(user);
        order.setStatus("PENDING");

        BigDecimal totalAmount = BigDecimal.ZERO;

        // 3. Loop through requested items
        for (OrderRequest.OrderItemRequest itemRequest : request.getItems()) {

            // Find the product in the DB
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found with ID: " + itemRequest.getProductId()));

            // Create an OrderItem
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setPrice(product.getPrice()); // Lock in the price at time of purchase

            // Calculate total price
            BigDecimal itemTotal = product.getPrice().multiply(new BigDecimal(itemRequest.getQuantity()));
            totalAmount = totalAmount.add(itemTotal);

            // Add to the order's list
            order.getOrderItems().add(orderItem);
        }

        order.setTotalAmount(totalAmount);

        // 4. Save to Database
        // Because of CascadeType.ALL on our Order entity, this saves the OrderItems automatically!
        Order savedOrder = orderRepository.save(order);

        // 5. Convert to DTO to send back to frontend safely
        return mapToResponse(savedOrder);
    }

    // Helper method to convert Entity to DTO
    private OrderResponse mapToResponse(Order order) {
        OrderResponse response = new OrderResponse();
        response.setOrderId(order.getId());
        response.setTotalAmount(order.getTotalAmount());
        response.setStatus(order.getStatus());
        response.setOrderDate(order.getOrderDate());

        List<OrderItemDto> itemDtos = new ArrayList<>();
        for (OrderItem item : order.getOrderItems()) {
            OrderItemDto dto = new OrderItemDto();
            dto.setProductId(item.getProduct().getId());
            dto.setProductName(item.getProduct().getName());
            dto.setQuantity(item.getQuantity());
            dto.setPrice(item.getPrice());
            itemDtos.add(dto);
        }

        response.setItems(itemDtos);
        return response;
    }
}