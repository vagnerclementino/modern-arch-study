package me.clementino.products.repository;

import me.clementino.products.entity.ProductEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repository interface for ProductEntity
 * 
 * Educational: Spring Data MongoDB automatically implements this interface
 * providing CRUD operations and custom query methods
 * 
 * Reference: https://docs.spring.io/spring-data/mongodb/docs/current/reference/html/#repositories
 */
@Repository
public interface ProductRepository extends MongoRepository<ProductEntity, String> {

    /**
     * Find products by name containing text (case-insensitive)
     */
    List<ProductEntity> findByNameContainingIgnoreCase(final String name);

    /**
     * Find products by price range
     */
    List<ProductEntity> findByPriceBetween(final BigDecimal minPrice, final BigDecimal maxPrice);

    /**
     * Find products by minimum commission rate
     */
    List<ProductEntity> findByCommissionGreaterThanEqual(final BigDecimal minCommission);

    /**
     * Custom query to find products with text search
     */
    @Query("{ $text: { $search: ?0 } }")
    List<ProductEntity> findByTextSearch(final String searchText);
}
