package com.examly.springapp.controller;

import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "https://8081-efaefacbccfcfbfbbecccacdebffbedece.premiumproject.examly.io")
public class ProductController {
    @Autowired
     private ProductService svc;
       
    
        @PostMapping
        public ResponseEntity<Product> create(@RequestBody Product p) {
            return ResponseEntity.status(HttpStatus.CREATED).body(svc.createProduct(p));
        }
        
        @GetMapping
        public ResponseEntity<List<Product>> list(
        @RequestParam(required = false) String category,
        @RequestParam(required = false) Double minPrice,
        @RequestParam(required = false) Double maxPrice) {
            return ResponseEntity.ok(svc.getProducts(category, minPrice, maxPrice));
        }
        
        @GetMapping("/{id}")
        public ResponseEntity<Product> getById(@PathVariable Long id) {
            return ResponseEntity.ok(svc.getProductById(id));
        }
               
        @PutMapping("/{id}")
        public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        Product updatedProduct = svc.updateProduct(id, product);
        return ResponseEntity.ok(updatedProduct);
    }
        @DeleteMapping("/{id}")
        public ResponseEntity<Void> delete(@PathVariable Long id) {
        svc.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
