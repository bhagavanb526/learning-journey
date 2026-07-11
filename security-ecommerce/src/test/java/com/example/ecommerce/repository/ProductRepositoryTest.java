package com.example.ecommerce.repository;

import com.example.ecommerce.entity.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository repository;

    @Test
    void testSaveProduct() {

        Product product = new Product();
        product.setName("Keyboard");
        product.setPrice(1500);

        repository.save(product);

        List<Product> list = repository.findAll();

        assertEquals(1, list.size());
        assertEquals("Keyboard", list.get(0).getName());
    }
}