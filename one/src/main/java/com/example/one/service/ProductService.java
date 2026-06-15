package com.example.one.service;

import com.example.one.exception.ResourceNotFoundException;
import com.example.one.model.Product;
import com.example.one.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product getProduct(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));
    }

    public Product createProduct(Product product) {
        return repository.save(product);
    }

    public Product updateProduct(Long id, Product updatedProduct) {

        Product product = getProduct(id);

        product.setName(updatedProduct.getName());
        product.setPrice(updatedProduct.getPrice());

        return repository.save(product);
    }

    public void deleteProduct(Long id) {

        Product product = getProduct(id);

        repository.delete(product);
    }
}