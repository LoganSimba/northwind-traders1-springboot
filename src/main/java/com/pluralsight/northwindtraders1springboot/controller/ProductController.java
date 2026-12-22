package com.pluralsight.northwindtraders1springboot.controller;


import com.pluralsight.northwindtraders1springboot.model.Product;
import com.pluralsight.northwindtraders1springboot.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }


    @GetMapping
    public ResponseEntity<List<Product>> getAllProduct() {
        return ResponseEntity.ok(productService.getAllProducts());
    }


    @PostMapping
    public Product creatProduct(Product product) {
        return productService.createProduct(product);
    }

    //get by Id
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok)//if the product id exist the return status ok, else error
                .orElse(ResponseEntity.notFound().build());
    }

    //added the update product controller
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long id,
            @RequestBody Product product) {//call the logic inside service and pass it the id and body, it will compute
        Product updated = productService.updateProduct(id, product);
        return ResponseEntity.ok(updated);
    }

    //added a path to delete the product by id as parameter
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);//direct the logic to the method in service that deletes a product by id
        return ResponseEntity.noContent().build();
    }

    //method to search by name
    @GetMapping("/search/name/{name}")
    public ResponseEntity<List<Product>> searchByName(@PathVariable String name) {
        // call the service and return the result

        List<Product> candidates = productService.searchByName(name);
        return ResponseEntity.ok(candidates);
    }
    //added the path and called the method in service which handles the logic
    //added the path and called the method in service which handles the logic
    @GetMapping("/search/category/{categoryId}")
    public ResponseEntity<List<Product>> searchByCategory(@PathVariable Long categoryId) {
        List<Product> products = productService.searchByCategory(categoryId);
        return ResponseEntity.ok(products);
    }
}
