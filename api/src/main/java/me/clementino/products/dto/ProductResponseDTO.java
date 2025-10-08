package me.clementino.products.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO record for Product response
 * 
 * Educational: Immutable data transfer object using Java records
 * Decouples internal entity structure from API response format
 * 
 * Reference: https://docs.oracle.com/en/java/javase/17/language/records.html
 */
public record ProductResponseDTO(
        String id,
        String name,
        String description,
        BigDecimal price,
        BigDecimal commission,
        String imageUrl,
        LocalDateTime dateCreated,
        LocalDateTime lastUpdated
) {}
