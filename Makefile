# Makefile for Scalable Architecture Study Project
# Educational project demonstrating modern microservices architecture
#
# Make documentation: https://www.gnu.org/software/make/manual/make.html
# Docker Compose CLI reference: https://docs.docker.com/compose/reference/

# Default target - shows help information
# .PHONY declares targets that don't create files
# Make .PHONY reference: https://www.gnu.org/software/make/manual/html_node/Phony-Targets.html
.PHONY: help start build stop clean logs status health test-endpoints setup-images

# Default goal when running 'make' without arguments
.DEFAULT_GOAL := help

# Colors for terminal output (educational: ANSI color codes)
# ANSI color codes reference: https://en.wikipedia.org/wiki/ANSI_escape_code#Colors
GREEN := \033[32m
YELLOW := \033[33m
RED := \033[31m
BLUE := \033[34m
RESET := \033[0m

# Help target - displays available commands with descriptions
# This uses advanced Make features for self-documenting Makefiles
# Reference: https://marmelab.com/blog/2016/02/29/auto-documented-makefile.html
help: ## Show this help message
	@echo "$(BLUE)Scalable Architecture Study Project$(RESET)"
	@echo "$(YELLOW)Educational Docker Compose setup with NGINX, Kong, HAProxy, React, and Spring Boot$(RESET)"
	@echo ""
	@echo "$(GREEN)Available commands:$(RESET)"
	@grep -E '^[a-zA-Z_-]+:.*?## .*$$' $(MAKEFILE_LIST) | sort | awk 'BEGIN {FS = ":.*?## "}; {printf "  $(BLUE)%-20s$(RESET) %s\n", $$1, $$2}'
	@echo ""
	@echo "$(YELLOW)Quick Start:$(RESET)"
	@echo "  Run '$(BLUE)make start$(RESET)' to build and start the entire stack"
	@echo ""
	@echo "$(YELLOW)Architecture Flow:$(RESET)"
	@echo "  Client → NGINX (port 80) → React SPA → Kong Gateway (port 8000) → HAProxy → Spring Boot APIs"
	@echo ""
	@echo "$(YELLOW)Key Educational Concepts:$(RESET)"
	@echo "  • Reverse Proxy (NGINX)"
	@echo "  • API Gateway with Rate Limiting (Kong + Redis)"
	@echo "  • Load Balancing (HAProxy)"
	@echo "  • Horizontal Scaling (3 API instances)"
	@echo "  • Health Checks and Service Dependencies"
	@echo "  • Network Isolation (frontend/backend)"

# Setup product images directory and sample images
# This demonstrates static file serving through NGINX
setup-images: ## Create sample product images for NGINX static serving
	@echo "$(YELLOW)Setting up product images for NGINX static serving...$(RESET)"
	@mkdir -p proxy/images
	@echo "Creating placeholder images for educational purposes..."
	# Create simple placeholder images (educational: using ImageMagick or simple text files)
	@echo "Digital Marketing Course Image" > proxy/images/digital-marketing-course.jpg
	@echo "Web Development Bootcamp Image" > proxy/images/web-dev-bootcamp.jpg
	@echo "Data Science Fundamentals Image" > proxy/images/data-science-fundamentals.jpg
	@echo "Mobile App Development Image" > proxy/images/mobile-app-dev.jpg
	@echo "Cloud Architecture Image" > proxy/images/cloud-architecture.jpg
	@echo "UI/UX Design Course Image" > proxy/images/ui-ux-design.jpg
	@echo "$(GREEN)✓ Product images created in proxy/images/$(RESET)"

# Compile Java API
build-artifact: ## Build Java API artifact (JAR) with Maven
	@echo "$(YELLOW)Building Java API artifact with Maven...$(RESET)"
	@echo "$(BLUE)Educational Note:$(RESET) Building Spring Boot JAR for containerization"
	cd api && mvn clean package -DskipTests
	@echo "$(GREEN)✓ API artifact built successfully$(RESET)"

# Build Docker image for API
build-image: build-artifact ## Build Docker image for API
	@echo "$(YELLOW)Building Docker image for API...$(RESET)"
	@echo "$(BLUE)Educational Note:$(RESET) Creating containerized API with non-root user"
	docker build -t products-api:latest ./api
	@echo "$(GREEN)✓ API Docker image built successfully$(RESET)"

# Compile Java API (deprecated - use build-artifact)
compile-api: build-artifact ## Compile Java API with Maven (deprecated - use build-artifact)

# Build React frontend
build-frontend: ## Build React frontend with npm
	@echo "$(YELLOW)Building React frontend with npm...$(RESET)"
	@echo "$(BLUE)Educational Note:$(RESET) Building React SPA for production"
	cd app && npm install && npm run build
	@echo "$(GREEN)✓ Frontend built successfully$(RESET)"

# Build all Docker images
# Docker Compose build reference: https://docs.docker.com/compose/reference/build/
build: setup-images build-artifacts ## Build all Docker images for the services
	@echo "$(YELLOW)Building Docker images for all services...$(RESET)"
	@echo "$(BLUE)Educational Note:$(RESET) This builds custom images for API, Frontend, Proxy, and Load Balancer"
	docker compose build --no-cache
	@echo "$(GREEN)✓ All images built successfully$(RESET)"

# Start the entire stack - Main command for the project
# Docker Compose up reference: https://docs.docker.com/compose/reference/up/
start: build ## Start the entire scalable architecture stack (main command)
	@echo "$(YELLOW)Starting scalable architecture stack...$(RESET)"
	@echo "$(BLUE)Educational Note:$(RESET) Services will start in dependency order due to health checks"
	@echo "$(BLUE)Startup Order:$(RESET) MongoDB → Redis → API instances → HAProxy → Kong → Frontend → NGINX"
	docker compose up -d
	@echo ""
	@echo "$(GREEN)✓ Stack started successfully!$(RESET)"
	@echo ""
	@echo "$(YELLOW)Access Points:$(RESET)"
	@echo "  • Frontend (NGINX):     http://localhost"
	@echo "  • Kong Gateway:         http://localhost:8000"
	@echo "  • Kong Admin:           http://localhost:8001"
	@echo "  • HAProxy Stats:        http://localhost:8080/stats"
	@echo "  • MongoDB:              mongodb://localhost:27017"
	@echo ""
	@echo "$(YELLOW)Educational URLs:$(RESET)"
	@echo "  • Product List:         http://localhost/api/products"
	@echo "  • Admin Panel:          http://localhost/admin (blocked externally)"
	@echo "  • Product Images:       http://localhost/images/"
	@echo ""
	@echo "Run '$(BLUE)make logs$(RESET)' to see service logs"
	@echo "Run '$(BLUE)make status$(RESET)' to check service health"

# Stop all services
# Docker Compose down reference: https://docs.docker.com/compose/reference/down/
stop: ## Stop all services
	@echo "$(YELLOW)Stopping all services...$(RESET)"
	docker compose down
	@echo "$(GREEN)✓ All services stopped$(RESET)"

# Clean up everything (containers, images, volumes)
# Educational: Demonstrates Docker cleanup best practices
clean: ## Clean up containers, images, and volumes (DESTRUCTIVE)
	@echo "$(RED)WARNING: This will remove all containers, images, and volumes!$(RESET)"
	@echo "$(YELLOW)Educational Note:$(RESET) This demonstrates Docker cleanup for development environments"
	@read -p "Are you sure? [y/N] " -n 1 -r; \
	echo ""; \
	if [[ $$REPLY =~ ^[Yy]$$ ]]; then \
		echo "$(YELLOW)Cleaning up Docker resources...$(RESET)"; \
		docker compose down -v --rmi all --remove-orphans; \
		docker system prune -f; \
		rm -rf proxy/images; \
		echo "$(GREEN)✓ Cleanup completed$(RESET)"; \
	else \
		echo "$(BLUE)Cleanup cancelled$(RESET)"; \
	fi

# Show logs from all services
# Docker Compose logs reference: https://docs.docker.com/compose/reference/logs/
logs: ## Show logs from all services (use Ctrl+C to exit)
	@echo "$(YELLOW)Showing logs from all services...$(RESET)"
	@echo "$(BLUE)Educational Note:$(RESET) Use Ctrl+C to exit log following"
	docker compose logs -f

# Show service status and health
# Educational: Demonstrates service monitoring
status: ## Show status and health of all services
	@echo "$(YELLOW)Service Status and Health:$(RESET)"
	@echo ""
	docker compose ps
	@echo ""
	@echo "$(YELLOW)Container Health Status:$(RESET)"
	@docker ps --format "table {{.Names}}\t{{.Status}}\t{{.Ports}}" | grep -E "(mongodb|redis|api[1-3]|haproxy|kong|frontend|nginx)"

# Check health of all services
# Educational: Demonstrates health check monitoring
health: ## Check detailed health status of all services
	@echo "$(YELLOW)Detailed Health Check Status:$(RESET)"
	@echo ""
	@echo "$(BLUE)MongoDB Health:$(RESET)"
	@docker exec mongodb mongosh --eval "db.adminCommand('ping')" 2>/dev/null || echo "$(RED)MongoDB not healthy$(RESET)"
	@echo ""
	@echo "$(BLUE)Redis Health:$(RESET)"
	@docker exec redis redis-cli ping 2>/dev/null || echo "$(RED)Redis not healthy$(RESET)"
	@echo ""
	@echo "$(BLUE)API Instances Health:$(RESET)"
	@for api in api1 api2 api3; do \
		echo -n "  $$api: "; \
		docker exec $$api curl -s -f http://localhost:8080/actuator/health >/dev/null 2>&1 && echo "$(GREEN)Healthy$(RESET)" || echo "$(RED)Unhealthy$(RESET)"; \
	done
	@echo ""
	@echo "$(BLUE)Kong Health:$(RESET)"
	@docker exec kong kong health 2>/dev/null || echo "$(RED)Kong not healthy$(RESET)"

# Test API endpoints through different access points
# Educational: Demonstrates the request flow through the architecture
test-endpoints: ## Test API endpoints through the architecture layers
	@echo "$(YELLOW)Testing API endpoints through architecture layers...$(RESET)"
	@echo ""
	@echo "$(BLUE)1. Testing direct Kong Gateway access (port 8000):$(RESET)"
	@curl -s -w "Status: %{http_code}\n" http://localhost:8000/products | head -3 || echo "$(RED)Kong Gateway not accessible$(RESET)"
	@echo ""
	@echo "$(BLUE)2. Testing through NGINX proxy (port 80):$(RESET)"
	@curl -s -w "Status: %{http_code}\n" http://localhost/api/products | head -3 || echo "$(RED)NGINX proxy not accessible$(RESET)"
	@echo ""
	@echo "$(BLUE)3. Testing blocked admin endpoint (should return error):$(RESET)"
	@curl -s -w "Status: %{http_code}\n" http://localhost/admin || echo "$(GREEN)Admin endpoint properly blocked$(RESET)"
	@echo ""
	@echo "$(BLUE)4. Testing static image serving:$(RESET)"
	@curl -s -w "Status: %{http_code}\n" http://localhost/images/digital-marketing-course.jpg | head -1 || echo "$(RED)Image serving not working$(RESET)"
	@echo ""
	@echo "$(YELLOW)Educational Note:$(RESET) This demonstrates the complete request flow:"
	@echo "  Client → NGINX → Kong Gateway → HAProxy → Spring Boot API"

# Development helpers
dev-logs: ## Show logs for development (API instances only)
	@echo "$(YELLOW)Showing API development logs...$(RESET)"
	docker compose logs -f api1 api2 api3

dev-restart-apis: ## Restart only API instances (for development)
	@echo "$(YELLOW)Restarting API instances...$(RESET)"
	docker compose restart api1 api2 api3
	@echo "$(GREEN)✓ API instances restarted$(RESET)"

# Database helpers
db-connect: ## Connect to MongoDB using application user
	@echo "$(YELLOW)Connecting to MongoDB as application user...$(RESET)"
	@echo "$(BLUE)Educational Note:$(RESET) Using application user 'products_app', not admin"
	docker exec -it mongodb mongosh -u products_app -p products_secure_2024 --authenticationDatabase products products

db-status: ## Show database status and collections
	@echo "$(YELLOW)Database Status:$(RESET)"
	@docker exec mongodb mongosh -u products_app -p products_secure_2024 --authenticationDatabase products products --eval "db.stats(); db.products.countDocuments();"

# Network inspection helpers
network-inspect: ## Inspect Docker networks (educational)
	@echo "$(YELLOW)Docker Networks Inspection:$(RESET)"
	@echo ""
	@echo "$(BLUE)Frontend Network:$(RESET)"
	@docker network inspect modern-arch-study_frontend | grep -A 10 "Containers" || echo "Network not found"
	@echo ""
	@echo "$(BLUE)Backend Network:$(RESET)"
	@docker network inspect modern-arch-study_backend | grep -A 10 "Containers" || echo "Network not found"
