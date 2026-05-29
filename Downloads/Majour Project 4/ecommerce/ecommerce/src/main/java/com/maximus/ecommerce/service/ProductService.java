package com.maximus.ecommerce.service;

import com.maximus.ecommerce.dto.ProductRequest;
import com.maximus.ecommerce.entity.Product;
import java.util.List;

public interface ProductService {
    Product addProduct(ProductRequest request);
    List<Product> getAllProducts();
    Product updateProduct(Long id, ProductRequest request); // New
    void deleteProduct(Long id);
}