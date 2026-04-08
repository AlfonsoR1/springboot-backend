package com.example.backend;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class controller {

    private final service productService;

    public controller(service productService) {
        this.productService = productService;
    }

    @GetMapping("/api/products")
    public List<model> getProducts() {
        return productService.getProducts();
    }

    @GetMapping("/api/products/{id}")
    public ResponseEntity<model> getProductById(@PathVariable int id) {
        model product = productService.getProductById(id);
        ResponseEntity<model> response;

        if (product != null) {
            response = ResponseEntity.ok(product);
        } else {
            response = ResponseEntity.notFound().build();
        }

        return response;
    }

    @PostMapping("/api/products")
    public model addProduct(@RequestBody model product) {
        return productService.addProduct(product);
    }
}