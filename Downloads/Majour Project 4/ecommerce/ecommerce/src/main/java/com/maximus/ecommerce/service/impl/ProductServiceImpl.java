package com.maximus.ecommerce.service.impl;

import com.maximus.ecommerce.dto.ProductRequest;
import com.maximus.ecommerce.entity.Product;
import com.maximus.ecommerce.repository.ProductRepository;
import com.maximus.ecommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // This annotation is CRUCIAL! It tells Spring this is our Chef.
@RequiredArgsConstructor // This Lombok annotation automatically creates our constructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Product updateProduct(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
    @Override
    public Product addProduct(ProductRequest request) {
        // Convert DTO to Entity
        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());

        // Save to database using Repository
        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
}