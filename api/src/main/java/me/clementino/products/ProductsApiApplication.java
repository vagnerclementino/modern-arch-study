package me.clementino.products;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot application class for Products API
 * 
 * Educational: This is the entry point for the Spring Boot application
 * The @SpringBootApplication annotation combines:
 * - @Configuration: Marks this as a configuration class
 * - @EnableAutoConfiguration: Enables Spring Boot's auto-configuration
 * - @ComponentScan: Enables component scanning in this package and sub-packages
 * 
 * Reference: https://docs.spring.io/spring-boot/docs/current/reference/html/using.html#using.using-the-springbootapplication-annotation
 */
@SpringBootApplication
public class ProductsApiApplication {

    /**
     * Main method - application entry point
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(ProductsApiApplication.class, args);
    }
}
