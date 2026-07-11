package com.example.ecommerce.service;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllProducts() {

        List<Product> products = Arrays.asList(
                new Product(1L, "Laptop", 50000),
                new Product(2L, "Phone", 25000)
        );

        when(repository.findAll()).thenReturn(products);

        List<Product> result = service.getAllProducts();

        assertEquals(2, result.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    void testSaveProduct() {

        Product product = new Product(1L, "Mouse", 600);

        when(repository.save(product)).thenReturn(product);

        Product saved = service.saveProduct(product);

        assertEquals("Mouse", saved.getName());
        verify(repository).save(product);
    }
}