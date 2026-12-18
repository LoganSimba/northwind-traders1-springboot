package com.pluralsight.northwindtraders1springboot.service;


import com.pluralsight.northwindtraders1springboot.model.Product;
import com.pluralsight.northwindtraders1springboot.repository.ProductRepository;
import jakarta.persistence.Id;
import jdk.management.jfr.ConfigurationInfo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private ProductRepository productRepository;


    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    public List<Product> getAllProducts() {
        //method fromt he repository
        return productRepository.findAll();
    }


    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product product) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));


        existingProduct.setName(product.getName());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setPrice(product.getPrice());

        return productRepository.save(existingProduct);
    }


    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    //logic for search by name
    public List<Product> searchByName(String name) {
        return productRepository.findAll().stream()//get all products and filter by name
                .filter(c -> c.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }


    //logic for search by category
    public List<Product> searchByCategory(Long category) {
        return productRepository.findByCategoryId(category);//call the method in repository interface that handle the query
    }

}
