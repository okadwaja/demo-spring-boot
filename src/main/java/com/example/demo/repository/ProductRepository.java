package com.example.demo.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.demo.model.Product;

@Repository
public class ProductRepository {

    private final List<Product> products = new ArrayList<>();
    private Long idCounter = 1L;

    public List<Product> findAll() {
        return products;
    }

    public Product save(Product product) {
        product.setId(idCounter++);
        products.add(product);
        return product;
    }

    public Product findById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void delete(Long id) {
        products.removeIf(p -> p.getId().equals(id));
    }
}
