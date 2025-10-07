package me.clementino.products.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.clementino.products.entity.ProductEntity;
import me.clementino.products.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Service class for Product business logic
 * 
 * Educational: Service layer contains business logic and coordinates
 * between controllers and repositories
 * 
 * Lombok annotations:
 * - @RequiredArgsConstructor: Generates constructor for final fields
 * - @Slf4j: Provides logger instance
 * 
 * Reference: https://docs.spring.io/spring-framework/docs/current/reference/html/core.html#beans-stereotype-annotations
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;

    /**
     * Find all products
     */
    public List<ProductEntity> findAll() {
        log.info("Finding all products");
        return productRepository.findAll();
    }

    /**
     * Find product by ID
     */
    public Optional<ProductEntity> findById(final String id) {
        log.info("Finding product by id: {}", id);
        return productRepository.findById(id);
    }

    /**
     * Save product
     */
    public ProductEntity save(final ProductEntity product) {
        log.info("Saving product: {}", product.getName());
        return productRepository.save(product);
    }

    /**
     * Delete product by ID
     */
    public void deleteById(final String id) {
        log.info("Deleting product by id: {}", id);
        productRepository.deleteById(id);
    }

    /**
     * Check if product exists by ID
     */
    public boolean existsById(final String id) {
        log.info("Checking if product exists by id: {}", id);
        return productRepository.existsById(id);
    }

    /**
     * Search products by name
     */
    public List<ProductEntity> searchByName(final String name) {
        log.info("Searching products by name: {}", name);
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    /**
     * Find products by price range
     */
    public List<ProductEntity> findByPriceRange(final BigDecimal minPrice, final BigDecimal maxPrice) {
        log.info("Finding products by price range: {} - {}", minPrice, maxPrice);
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }

    /**
     * Find products by minimum commission
     */
    public List<ProductEntity> findByMinCommission(final BigDecimal minCommission) {
        log.info("Finding products by minimum commission: {}", minCommission);
        return productRepository.findByCommissionGreaterThanEqual(minCommission);
    }

    /**
     * Full text search
     */
    public List<ProductEntity> textSearch(final String searchText) {
        log.info("Performing text search: {}", searchText);
        return productRepository.findByTextSearch(searchText);
    }
}
