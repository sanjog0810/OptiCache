package com.example.opticacheapi.service;


import com.example.opticacheapi.model.Product;
import com.example.opticacheapi.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Cacheable(value = "product", key = "#id")
    public Optional<Product> getProductById(Long id) {
        log.info("### Fetching product with ID {} from DATABASE. ###", id);
        return productRepository.findById(id);
    }

    @Cacheable(value = "productsByCategory", key = "#category")
    public List<Product> getProductsByCategory(String category) {
        log.info("### Fetching products for category '{}' from DATABASE. ###", category);
        return productRepository.findByCategory(category);
    }

    @CachePut(value = "product", key = "#id")
    public Product updateProduct(Long id, Product productDetails) {
        log.info("### UPDATING cache for product ID {} ###", id);
        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        product.setName(productDetails.getName());
        product.setCategory(productDetails.getCategory());
        product.setPrice(productDetails.getPrice());
        return productRepository.save(product);
    }

    @Caching(evict = {
            @CacheEvict(value = "product", key = "#id"),
            @CacheEvict(value = "productsByCategory", allEntries = true) // Evict all category lists
    })
    public void deleteProduct(Long id) {
        log.info("### EVICTING cache for product ID {} ###", id);
        productRepository.deleteById(id);
    }

    // ADD THIS METHOD TO your existing ProductService.java
    public String benchmarkCategorySearch(String category) {
        // --- Test 1: Direct Database Fetch ---
        long dbStartTime = System.currentTimeMillis();
        productRepository.findByCategory(category); // The actual call
        long dbEndTime = System.currentTimeMillis();
        long dbDuration = dbEndTime - dbStartTime;

        // --- Test 2: Cached Fetch ---
        long cacheStartTime = System.currentTimeMillis();
        // This call will hit the cache because of the @Cacheable annotation
        getProductsByCategory(category);
        long cacheEndTime = System.currentTimeMillis();
        long cacheDuration = cacheEndTime - cacheStartTime;

        return String.format(
                "Benchmark Results for category '%s':\n" +
                        "Direct Database Fetch Time: %d ms\n" +
                        "Cached Fetch Time: %d ms\n" +
                        "Performance Improvement: ~%.2fx faster",
                category, dbDuration, cacheDuration, (double)dbDuration / (cacheDuration + 1) // Avoid division by zero
        );
    }
}
