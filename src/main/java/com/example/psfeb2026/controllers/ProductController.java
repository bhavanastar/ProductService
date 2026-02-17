package com.example.psfeb2026.controllers;

import com.example.psfeb2026.commons.AuthCommons;
import com.example.psfeb2026.exceptions.ProductNotFoundException;
import com.example.psfeb2026.models.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.psfeb2026.services.ProductService;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private ProductService productService;
    private RestTemplate restTemplate;

    public ProductController(ProductService productService,
                             RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
        this.productService = productService;
    }

    @GetMapping("/{productId}")
    public ResponseEntity<Product> callSampleAPI(@PathVariable("productId") Long productId) {
        restTemplate.getForEntity(
                "http://userservice/users/sample",
                Void.class
        );

        Product product = null;
        return new ResponseEntity<>(product, HttpStatus.OK);
    }

    @GetMapping("/{productId}/{tokenValue}")
    public ResponseEntity<Product> getSingleProduct(@PathVariable("productId") Long productId, @PathVariable("tokenValue") String tokenValue) throws ProductNotFoundException {
        restTemplate.getForEntity(
                "http://userservice/users/sample",
                Void.class
        );

        Product product = null;
        ResponseEntity<Product> responseEntity = null;

        if(AuthCommons.validateToken(tokenValue)) {
            product = productService.getSingleProduct(productId);
            responseEntity = new ResponseEntity<>(product, HttpStatus.OK);
        } else {
            responseEntity = new ResponseEntity<>(product, HttpStatus.UNAUTHORIZED);
        }
        return responseEntity;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @PostMapping("")
    public Product createProduct(@RequestBody Product product) {
        return null;
    }

    @PutMapping("/{id}")
    public Product replaceProduct(@PathVariable("id") Long productId, @RequestBody Product product) {
        return null;
    }



}
