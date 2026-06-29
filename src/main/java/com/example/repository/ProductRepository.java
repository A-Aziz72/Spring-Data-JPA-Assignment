package com.example.repository;

import org.springframework.data.repository.CrudRepository;
import com.example.model.Product;

public interface ProductRepository extends CrudRepository<Product, Long> {
}