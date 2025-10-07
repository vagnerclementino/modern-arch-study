package me.clementino.products.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Product entity representing digital products for affiliate promotion
 * 
 * Educational: This entity demonstrates:
 * - MongoDB document mapping with Spring Data
 * - Bean validation annotations for data integrity
 * - Optimistic locking with @Version
 * - Indexing for performance optimization (@Indexed)
 * - Lombok annotations for clean code
 * - Spring Data auditing for automatic timestamp management
 * 
 * Lombok annotations used:
 * - @Data: Generates getters, setters, toString, equals, and hashCode
 * - @NoArgsConstructor: Generates default constructor (required by Spring Data)
 * - @AllArgsConstructor: Generates constructor with all fields
 * - @Builder: Enables builder pattern for object creation
 * - @EqualsAndHashCode: Customizes equals/hashCode to exclude certain fields
 * 
 * Spring Data auditing annotations:
 * - @CreatedDate: Automatically sets creation timestamp
 * - @LastModifiedDate: Automatically updates modification timestamp
 * 
 * References:
 * - Spring Data MongoDB: https://docs.spring.io/spring-data/mongodb/docs/current/reference/html/
 * - Spring Data Auditing: https://docs.spring.io/spring-data/mongodb/docs/current/reference/html/#auditing
 * - Bean Validation: https://docs.spring.io/spring-boot/docs/current/reference/html/io.html#io.validation
 * - Lombok: https://projectlombok.org/features/all
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(exclude = {"dateCreated", "lastUpdated", "version"})
@Document(collection = "products")
public class ProductEntity {

    /**
     * Unique identifier for the product
     * Educational: MongoDB automatically generates ObjectId for _id field
     * Spring Data MongoDB maps 'id' property to '_id' field automatically
     */
    @Id
    private String id;

    /**
     * Product name - indexed for search performance
     * Educational: @Indexed creates a database index for faster queries
     * The corresponding index is created in db/mongo/mongo-init.js
     */
    @NotBlank(message = "Product name is required")
    @Size(min = 3, max = 100, message = "Product name must be between 3 and 100 characters")
    @Indexed
    private String name;

    /**
     * Product description
     */
    @NotBlank(message = "Product description is required")
    @Size(min = 10, max = 1000, message = "Product description must be between 10 and 1000 characters")
    private String description;

    /**
     * Product price in decimal format
     * Educational: Using BigDecimal for precise monetary calculations
     */
    @NotNull(message = "Product price is required")
    @Positive(message = "Product price must be positive")
    private BigDecimal price;

    /**
     * Commission rate for affiliates (0 <= commission < 0.2)
     * Educational: Commission is a decimal between 0 and 0.2 (0% to 20%)
     */
    @NotNull(message = "Commission rate is required")
    @DecimalMin(value = "0.0", message = "Commission must be at least 0%")
    @DecimalMax(value = "0.19", message = "Commission must be less than 20%")
    private BigDecimal commission;

    /**
     * URL for product image (served by NGINX)
     * Educational: Images are served as static content by NGINX proxy
     */
    @NotBlank(message = "Image URL is required")
    private String imageUrl;

    /**
     * Creation timestamp - automatically managed by Spring Data
     * Educational: @CreatedDate automatically sets this field on entity creation
     * Requires @EnableMongoAuditing in configuration
     */
    @CreatedDate
    private LocalDateTime dateCreated;

    /**
     * Last update timestamp - automatically managed by Spring Data
     * Educational: @LastModifiedDate automatically updates this field on entity modification
     * Requires @EnableMongoAuditing in configuration
     */
    @LastModifiedDate
    private LocalDateTime lastUpdated;

    /**
     * Version for optimistic locking
     * Educational: Prevents concurrent modification conflicts
     * Reference: https://docs.spring.io/spring-data/mongodb/docs/current/reference/html/#mongo.optimistic-locking
     */
    @Version
    private Long version;
}
