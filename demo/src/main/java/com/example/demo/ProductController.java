package com.example.demo;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    @Autowired
    private ProductRepository repository;

    // Task 2.A: Create a Product (POST)
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product savedProduct = repository.save(product);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }

    // Task 2.B: Get Product by ID (GET)
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product with " + id + " not found"));
        return ResponseEntity.ok(product);
    }

    // Task 2.E: Update a Product (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product productDetails) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product with " + id + " not found"));

        product.setName(productDetails.getName());
        // If you have a price field in your Product class, uncomment the line below:
        // product.setPrice(productDetails.getPrice());

        Product updatedProduct = repository.save(product);
        return ResponseEntity.ok(updatedProduct);
    }

    // Task 2.F (Part 1): Get All Products (GET)
    @GetMapping
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // Task 2.F (Part 2): Delete a Product (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product with " + id + " not found"));

        repository.delete(product);
        return ResponseEntity.noContent().build();
    }
}