package com.anil.productapiclient.controller;

import com.anil.productapiclient.model.Product;
import com.anil.productapiclient.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // ✅ 1. Get all products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // ✅ 2. Get products with price < 600
    @GetMapping("/price")
    public ResponseEntity<List<Product>> getProductsBelow600() {
        return ResponseEntity.ok(productService.getProductsBelowPrice(600));
    }

    // ✅ 3. Search by product name (e.g., ?name=Apple iPhone 12 Pro Max)
    @GetMapping("/name")
    public ResponseEntity<List<Product>> getProductsByName(@RequestParam String name) {
        return ResponseEntity.ok(productService.getProductsByName(name));
    }
}
