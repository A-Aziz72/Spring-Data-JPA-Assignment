package com.example.controller;

import com.example.model.Product;
import com.example.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataLoader(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        // Only load data if table is empty
        if (productRepository.count() == 0) {
            productRepository.save(new Product("Laptop", 1299.99, 10));
            productRepository.save(new Product("Wireless Mouse", 29.99, 50));
            productRepository.save(new Product("Mechanical Keyboard", 89.99, 30));
            productRepository.save(new Product("USB-C Hub", 49.99, 25));
        }
    }
}