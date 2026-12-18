package com.pluralsight.northwindtraders1springboot.model;


import jakarta.persistence.*;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

import java.math.BigDecimal;

@Entity
@Table(name = "Products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ProductId")
    private Long ProductId;


    @Column(name = "ProductName")
    private String name;


    @Column(name = "CategoryID")
    private Long category;

    @Column(name = "UnitPrice")
    private BigDecimal price;

    public Long getProductId() {
        return ProductId;
    }

    public void setProductId(Long productId) {
        ProductId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getCategory() {
        return category;
    }

    public void setCategory(Long category) {
        this.category = category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
