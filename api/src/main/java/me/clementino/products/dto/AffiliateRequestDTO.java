package me.clementino.products.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO record for affiliate registration request
 * 
 * Educational: Java records provide immutable data carriers
 * with automatic generation of constructor, getters, equals, hashCode, and toString
 * 
 * Reference: https://docs.oracle.com/en/java/javase/17/language/records.html
 */
public record AffiliateRequestDTO(
        @Email(message = "Email must be valid")
        @NotBlank(message = "Email is required")
        String email
) {}
