package com.maximus.ecommerce.controller;

import com.maximus.ecommerce.dto.ProductRequest;
import com.maximus.ecommerce.entity.Product;
import com.maximus.ecommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Tells Spring this class handles REST API requests
@RequestMapping("/api/products") // The base URL for all methods in this class
@RequiredArgsConstructor
public class ProductController {

    // We inject the Interface, NOT the Impl class. This is good architecture!
    private final ProductService productService;

    // API to add a new product
    // URL: POST http://localhost:8080/api/products
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody ProductRequest request) {
        Product createdProduct = productService.addProduct(request);
        return ResponseEntity.ok(createdProduct);
    }

    // API to get all products
    // URL: GET http://localhost:8080/api/products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody ProductRequest request) {
        return ResponseEntity.ok(productService.updateProduct(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok("Product deleted successfully");
    }
}