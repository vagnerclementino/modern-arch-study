# Spring Boot API Dockerfile
# Reference: https://docs.docker.com/develop/dev-best-practices/

# Base image with Java 25 JDK using Eclipse Temurin (more stable)
# Reference: https://hub.docker.com/_/eclipse-temurin
FROM eclipse-temurin:25-jdk

# Create non-root user for security
# Reference: https://docs.docker.com/develop/dev-best-practices/#dont-run-processes-as-root-inside-containers
RUN groupadd -r app && useradd -r -g app app

WORKDIR /app

# Copy compiled JAR file from Maven build
# Reference: https://spring.io/guides/topicals/spring-boot-docker/
COPY target/products-api-1.0.0.jar app.jar

# Change ownership to app user
RUN chown -R app:app /app

# Switch to non-root user
USER app

# Expose application port
# Reference: https://docs.docker.com/engine/reference/builder/#expose
EXPOSE 8080

# Run Spring Boot application
# Reference: https://docs.docker.com/engine/reference/builder/#cmd
CMD ["java", "-jar", "app.jar"]
