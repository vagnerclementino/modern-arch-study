package me.clementino.products.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.clementino.products.dto.AffiliateRequestDTO;
import me.clementino.products.dto.ProductResponseDTO;
import me.clementino.products.mapper.ProductMapper;
import me.clementino.products.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

/**
 * REST Controller for Product operations
 * <p>
 * Educational: Demonstrates REST API design with Spring Boot using:
 * - Java 8+ streams and lambdas for functional programming
 * - DTOs for decoupling entity from API response
 * - MapStruct for entity-to-DTO mapping
 * - Optional handling with method references
 * <p>
 * Reference: <a href="https://docs.spring.io/spring-framework/docs/current/reference/html/web.html#mvc-controller">...</a>
 */
@RestController
@RequestMapping("/v1/products")
@RequiredArgsConstructor
@Slf4j
@Validated
public class ProductController {

    private final ProductService productService;
    private final ProductMapper productMapper;

    /**
     * List all products
     */
    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
        return Optional.of(productService.findAll())
                .filter(products -> !products.isEmpty())
                .map(products -> {
                    log.info("GET /products - Found {} products", products.size());
                    return ResponseEntity.ok(productMapper.toResponseDTOList(products));
                })
                .orElseGet(() -> {
                    log.info("GET /products - No products found");
                    return ResponseEntity.ok(List.of());
                });
    }

    /**
     * Get product by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable final String id) {
        log.info("GET /products/{} - Getting product by ID", id);
        
        return productService.findById(id)
                .map(product -> {
                    log.info("Product found: {}", product.getName());
                    return ResponseEntity.ok(productMapper.toResponseDTO(product));
                })
                .orElseGet(() -> {
                    log.info("Product not found with id: {}", id);
                    return ResponseEntity.notFound().build();
                });
    }

    /**
     * Register affiliate for product
     */
    @PostMapping("/{id}/affiliate")
    public ResponseEntity<String> registerAffiliate(
            @PathVariable final String id,
            @RequestBody @Valid final AffiliateRequestDTO request) {
        
        log.info("POST /products/{}/affiliate - Registering affiliate: {}", id, request.email());
        
        return Optional.of(id)
                .filter(productService::existsById)
                .map(productId -> {
                    log.info("Affiliate {} registered for product {}", request.email(), productId);
                    return ResponseEntity.ok("Affiliate registered successfully for product: " + productId);
                })
                .orElseGet(() -> {
                    log.info("Product not found for affiliate registration: {}", id);
                    return ResponseEntity.notFound().build();
                });
    }

    /**
     * Delete product (internal-only endpoint)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteProduct(@PathVariable final String id) {
        log.info("DELETE /products/{} - Deleting product", id);
        
        return Optional.of(id)
                .filter(productService::existsById)
                .map(productId -> {
                    productService.deleteById(productId);
                    log.info("Product deleted successfully: {}", productId);
                    return ResponseEntity.noContent().build();
                })
                .orElseGet(() -> {
                    log.info("Product not found for deletion: {}", id);
                    return ResponseEntity.notFound().build();
                });
    }
}
