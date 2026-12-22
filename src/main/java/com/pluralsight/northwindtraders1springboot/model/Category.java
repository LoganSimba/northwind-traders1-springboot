package com.pluralsight.northwindtraders1springboot.model;

import jakarta.persistence.*;

    @Entity
    @Table(name = "Categories")
    public class Category {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "CategoryID")
        private Long CategoryID;

        @Column(name = "CategoryName")
        private String CategoryName;

        public Long getCategoryID() {
            return CategoryID;
        }

        public void setCategoryID(Long categoryID) {
            CategoryID = categoryID;
        }

        public String getCategoryName() {
            return CategoryName;
        }

        public void setCategoryName(String categoryName) {
            CategoryName = categoryName;
        }
    }
