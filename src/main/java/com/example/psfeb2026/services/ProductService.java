package com.example.psfeb2026.services;

import com.example.psfeb2026.exceptions.ProductNotFoundException;
import com.example.psfeb2026.models.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();

    Product getSingleProduct(Long productId) throws ProductNotFoundException;

    Product createProduct(Product product);

    Product updateProduct(Long productId, Product product);

}
