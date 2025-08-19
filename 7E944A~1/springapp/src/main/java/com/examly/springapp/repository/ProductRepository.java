package com.examly.springapp.repository;

import com.examly.springapp.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // Object findById = null;
    List<Product> findByCategoryIgnoreCase(String category);
    List<Product> findByPriceBetween(Double min, Double max);
    List<Product> findByPriceGreaterThanEqual(Double minPrice);
    List<Product> findByPriceLessThanEqual(Double maxPrice);
    List<Product> findByCategoryIgnoreCaseAndPriceBetween(String category, Double min, Double max);
}

