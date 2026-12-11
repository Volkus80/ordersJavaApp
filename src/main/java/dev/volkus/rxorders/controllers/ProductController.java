package dev.volkus.rxorders.controllers;

import dev.volkus.rxorders.models.Product;
import dev.volkus.rxorders.services.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Vladimir Kazakov
 */
@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public List<Product> getProducts() {
        return productService.getProducts();
    }

    @GetMapping("/{code}")
    public Product getProduct(@PathVariable String code) {
        return productService.findByCode(code);
    }

    @PostMapping
    public ResponseEntity<Product> addProduct(@Valid @RequestBody Product product, BindingResult bindingResult) {
        Product createdProduct = productService.createProduct(product, bindingResult);
        return ResponseEntity.status(201).body(createdProduct);
    }

    @PutMapping
    public Product updateProduct(@Valid @RequestBody Product product, BindingResult bindingResult) {
        return productService.updateProduct(product, bindingResult);
    }
}
