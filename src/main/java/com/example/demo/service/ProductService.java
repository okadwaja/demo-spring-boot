package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.dto.ProductDto;
import com.example.demo.repository.ProductRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAll() {
        return repository.findAll();
    }

    public Product create(ProductDto dto) {
        Product product = new Product(null, dto.getName(), dto.getPrice());
        return repository.save(product);
    }

    public Product getById(Long id) {
        return repository.findById(id);
    }

    public Product update(Long id, ProductDto dto) {
        Product existing = repository.findById(id);
        if (existing == null) {
            return null;
        }
        existing.setName(dto.getName());
        existing.setPrice(dto.getPrice());
        return existing;
    }

    public boolean delete(Long id) {
        Product existing = repository.findById(id);
        if (existing == null) return false;
        repository.delete(id);
        return true;
    }
}
