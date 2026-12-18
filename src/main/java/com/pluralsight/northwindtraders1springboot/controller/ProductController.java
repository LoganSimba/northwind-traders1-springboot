package com.pluralsight.northwindtraders1springboot.controller;


import com.pluralsight.northwindtraders1springboot.model.Product;
import com.pluralsight.northwindtraders1springboot.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }


    @GetMapping
    public ResponseEntity<List<Product>> getAllProduct(){
        return  ResponseEntity.ok(productService.getAllProducts());
    }


    @PostMapping
    public Product creatProduct(Product product){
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

}
