package com.example.Unit.Test.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Unit.Test.model.Product;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final Map<Long, Product> productRepo = new HashMap<>();

    public ProductController() {
        productRepo.put(1L, new Product(1L, "Laptop", 1200.0));
        productRepo.put(2L, new Product(2L, "Phone", 800.0));
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return new ArrayList<>(productRepo.values());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = productRepo.get(id);
        return product != null ? ResponseEntity.ok(product) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        productRepo.put(product.getId(), product);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }
}