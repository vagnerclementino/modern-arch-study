package me.clementino.products.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

/**
 * MongoDB configuration class
 * 
 * Educational: This configuration enables Spring Data MongoDB auditing
 * which automatically manages @CreatedDate and @LastModifiedDate fields
 * 
 * @EnableMongoAuditing enables:
 * - Automatic population of @CreatedDate fields on entity creation
 * - Automatic update of @LastModifiedDate fields on entity modification
 * - Support for @CreatedBy and @LastModifiedBy (if auditor aware is configured)
 * 
 * Reference: https://docs.spring.io/spring-data/mongodb/docs/current/reference/html/#auditing
 */
@Configuration
@EnableMongoAuditing
public class MongoConfig {
    // Configuration is handled by annotations
    // Additional beans can be defined here if needed
}
