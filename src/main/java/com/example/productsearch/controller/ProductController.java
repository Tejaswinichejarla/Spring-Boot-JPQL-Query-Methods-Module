package com.example.productsearch.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.productsearch.entity.Product;
import com.example.productsearch.repository.ProductRepository;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository repository;

    // Search by category
    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return repository.findByCategory(category);
    }

    // Filter by price range
    @GetMapping("/filter")
    public List<Product> getProductsByPriceRange(@RequestParam double min,
                                                 @RequestParam double max) {
        return repository.findByPriceBetween(min, max);
    }

    // Sorted products
    @GetMapping("/sorted")
    public List<Product> getSortedProducts() {
        return repository.sortByPrice();
    }

    // Expensive products
    @GetMapping("/expensive/{price}")
    public List<Product> getExpensiveProducts(@PathVariable double price) {
        return repository.findExpensiveProducts(price);
    }
}