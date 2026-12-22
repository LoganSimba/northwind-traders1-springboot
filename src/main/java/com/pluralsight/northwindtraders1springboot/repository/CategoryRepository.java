package com.pluralsight.northwindtraders1springboot.repository;

import com.pluralsight.northwindtraders1springboot.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
