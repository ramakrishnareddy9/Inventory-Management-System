package com.inventory.service;

import com.inventory.model.Product;
import com.inventory.repository.ProductRepository;
import java.util.List;

public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public void addProduct(Product product) {
        if (repository.findById(product.getId()).isPresent()) {
            throw new IllegalArgumentException("Product with ID " + product.getId() + " already exists.");
        }
        repository.save(product);
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product getProduct(String id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Product not found"));
    }

    public void updateProduct(Product product) {
        if (repository.findById(product.getId()).isEmpty()) {
            throw new IllegalArgumentException("Product not found to update.");
        }
        repository.update(product);
    }

    public void deleteProduct(String id) {
        if (repository.findById(id).isEmpty()) {
            throw new IllegalArgumentException("Product not found to delete.");
        }
        repository.deleteById(id);
    }
}
