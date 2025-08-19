package com.examly.springapp.service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    @Autowired private ProductRepository repo;
    public Product createProduct(Product product) {
        if (!isValid(product)) throw new IllegalArgumentException("Invalid product data");
        return repo.save(product);
    }
    public List<Product> getProducts(String category, Double min, Double max) {
        if (category != null && min != null && max != null) {
           return repo.findByCategoryIgnoreCaseAndPriceBetween(category, min, max);
        }
        if (category != null) return repo.findByCategoryIgnoreCase(category);
        if (min != null && max != null) return repo.findByPriceBetween(min, max);
        if (min != null) return repo.findByPriceGreaterThanEqual(min);
        if (max != null) return repo.findByPriceLessThanEqual(max);
        return repo.findAll();
    }
    public Product getProductById(Long id) {
        return repo.findById(id)
        .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }
    public void deleteProduct(Long id) {
        if (!repo.existsById(id)) throw new RuntimeException("Product not found with id: " + id);
        repo.deleteById(id);
    }
    private boolean isValid(Product p) {
        return p != null &&
        p.getName() != null && !p.getName().isBlank() &&
        p.getPrice() != null && p.getPrice() > 0 &&
        p.getCategory() != null && !p.getCategory().isBlank()&&
        p.getStockQuantity() != null;
    }
    public Product updateProduct(Long id, Product updated) {
        Product existing = repo.findById(id)
        .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        if (!isValid(updated)) {
            throw new IllegalArgumentException("Invalid product data");
            }
            existing.setName(updated.getName());
            existing.setDescription(updated.getDescription());
            existing.setPrice(updated.getPrice());
            existing.setCategory(updated.getCategory());
            existing.setStockQuantity(updated.getStockQuantity());
            return repo.save(existing);
            }
        }
