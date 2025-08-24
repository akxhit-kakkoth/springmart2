package com.drapoz.springmart.service;

import com.drapoz.springmart.model.Product;
import com.drapoz.springmart.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Marks this as a service component
public class ProductService {

    @Autowired // Asks Spring to inject the ProductRepository instance
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }
}