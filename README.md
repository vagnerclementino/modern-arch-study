# Scalable Architecture Study Project

> [!NOTE]
> **Educational Project**: This is a learning-focused project designed to demonstrate modern scalable architecture patterns. It combines NGINX reverse proxy, Kong API Gateway with Redis rate limiting, HAProxy load balancer, React SPA frontend, and Java Spring Boot backend with MongoDB.

> [!IMPORTANT]
> **Purpose**: This project is intended for educational and learning purposes only. It demonstrates best practices in microservices architecture, containerization, and DevOps practices.

## 🏗️ Architecture Overview

This project demonstrates a complete scalable microservices architecture with the following request flow:

```mermaid
sequenceDiagram
    participant Client
    participant NGINX
    participant SPA
    participant Kong
    participant HAProxy
    participant API

    Client->>NGINX: GET /products
    NGINX->>SPA: Serve SPA assets and cached images
    SPA->>Kong: GET /products
    Kong->>HAProxy: GET /products (rate limited)
    HAProxy->>API: GET /products (load balanced)
    API-->>HAProxy: Products JSON (including imageUrl)
    HAProxy-->>Kong: Products JSON
    Kong-->>SPA: Products JSON
    SPA-->>Client: Render product list
```

### 🔧 Components and Benefits

#### **NGINX Reverse Proxy** ([Documentation](https://nginx.org/en/docs/))
- **Role**: Web server, reverse proxy, and static file serving
- **Benefits**: 
  - High-performance static content delivery
  - SSL termination and security
  - Request routing and load distribution
  - Caching for improved performance
- **Features**: 
  - Serves React SPA on port 80
  - Caches product images under `/images/`
  - Blocks external access to `/admin` routes
  - Blocks external `DELETE` operations

#### **Kong API Gateway** ([Documentation](https://docs.konghq.com/))
- **Role**: API management, authentication, and rate limiting
- **Benefits**:
  - Centralized API management
  - Rate limiting and throttling
  - Authentication and authorization
  - Request/response transformation
  - Analytics and monitoring
- **Features**:
  - Exposes backend APIs on port 8000
  - Redis-based rate limiting
  - Declarative configuration (DB-less mode)
  - Plugin ecosystem for extensibility

#### **HAProxy Load Balancer** ([Documentation](https://www.haproxy.org/download/2.8/doc/configuration.txt))
- **Role**: Load balancing and high availability
- **Benefits**:
  - Distributes traffic across multiple instances
  - Health checks and automatic failover
  - Session persistence and sticky sessions
  - Real-time statistics and monitoring
- **Features**:
  - Balances traffic across 3 API instances
  - Health checks for instance availability
  - Statistics dashboard on port 8080

#### **React SPA Frontend** ([Documentation](https://react.dev/))
- **Role**: User interface and client-side application
- **Benefits**:
  - Modern, responsive user interface
  - Client-side routing and navigation
  - Component-based architecture
  - Optimized bundle size and performance
- **Features**:
  - React 19 + TypeScript + Tailwind CSS
  - Product listing for digital products
  - Admin panel (internal access only)
  - Webpack compilation and optimization

#### **Spring Boot API Backend** ([Documentation](https://spring.io/projects/spring-boot))
- **Role**: Business logic and data processing
- **Benefits**:
  - Robust enterprise-grade framework
  - Auto-configuration and convention over configuration
  - Built-in monitoring with Actuator
  - Comprehensive ecosystem and community
- **Features**:
  - Java 25 + Spring Boot 3.5.6
  - MongoDB integration with Spring Data
  - REST API with Swagger documentation
  - Health checks and metrics

## 📁 Project Structure

```
/
├── app/                    # React SPA Frontend
│   ├── src/               # React source code
│   ├── public/            # Static assets
│   ├── package.json       # Node.js dependencies
│   └── Dockerfile         # Frontend container
├── api/                   # Spring Boot Backend
│   ├── src/main/java/     # Java source code
│   ├── src/main/resources/ # Configuration files
│   ├── pom.xml            # Maven dependencies
│   └── Dockerfile         # API container
├── proxy/                 # NGINX Configuration
│   ├── nginx.conf         # NGINX configuration
│   ├── images/            # Static product images
│   └── Dockerfile         # NGINX container
├── gateway/               # Kong Configuration
│   ├── kong.yml           # Kong declarative config
│   └── plugins/           # Custom Kong plugins
├── lb/                    # HAProxy Configuration
│   ├── haproxy.cfg        # HAProxy configuration
│   └── Dockerfile         # HAProxy container
├── db/                    # Database Configuration
│   └── mongo/
│       └── mongo-init.js  # MongoDB initialization
├── docs/                  # Documentation
│   ├── c4-simple.puml     # Simple architecture diagram
│   └── c4-scalable.puml   # Scalable architecture diagram
├── docker-compose.yml     # Multi-container orchestration
├── Makefile              # Project automation
└── README.md             # This file
```

## 🌍 Environment Variables

This project uses [direnv](https://direnv.net/) for automatic environment variable management. Environment variables are loaded automatically when you enter the project directory.

### Setup Environment Variables

1. **Install direnv** (if not already installed):
   ```bash
   # macOS
   brew install direnv
   
   # Ubuntu/Debian
   sudo apt install direnv
   
   # Add to your shell profile (~/.bashrc, ~/.zshrc)
   eval "$(direnv hook bash)"  # for bash
   eval "$(direnv hook zsh)"   # for zsh
   ```

2. **Copy environment template**:
   ```bash
   cp .envrc.example .envrc
   ```

3. **Allow direnv to load variables**:
   ```bash
   direnv allow
   ```

### Available Environment Variables

| Variable | Default | Description |
|----------|---------|-------------|
| `MONGO_DATABASE` | `products` | MongoDB database name |
| `MONGO_USERNAME` | `products_app` | MongoDB application user |
| `MONGO_PASSWORD` | `products_secure_2024` | MongoDB user password |
| `MONGO_HOST` | `mongo` | MongoDB host (container name) |
| `MONGO_PORT` | `27017` | MongoDB port |
| `SPRING_PROFILES_ACTIVE` | `local` | Spring Boot active profile |
| `SERVER_PORT` | `8080` | API server port |
| `APP_NAME` | `api-product-affiliation` | Application name |

### Environment Files

- **`.envrc.example`**: Template with default values (committed to git)
- **`.envrc`**: Your local environment variables (ignored by git)

> [!TIP]
> **Automatic Loading**: When you `cd` into the project directory, direnv automatically loads the environment variables from `.envrc`. When you leave the directory, the variables are unloaded.

> [!NOTE]
> **Security**: The `.envrc` file is gitignored to prevent accidental commit of sensitive credentials. Always use `.envrc.example` as a template.

## 🚀 Quick Start

> [!WARNING]
> **Prerequisites Required**: Make sure you have Docker, Docker Compose, Make, and curl installed before proceeding.

### Prerequisites
- Docker and Docker Compose
- Make (for automation commands)
- curl (for testing endpoints)
- direnv (for environment variable management)

### Main Commands

```bash
# Show all available commands with descriptions
make help

# Start the entire stack (builds images and starts services)
make start

# Check service status and health
make status

# View logs from all services
make logs

# Stop all services
make stop

# Clean up everything (containers, images, volumes)
make clean
```

> [!TIP]
> **First Time Setup**: Run `make start` and wait for all services to become healthy. This may take a few minutes on the first run as Docker images need to be built.

### 🔍 Access Points

After running `make start`, the following endpoints will be available:

| Service | URL | Description |
|---------|-----|-------------|
| **Frontend** | http://localhost:8080 | React SPA served by NGINX |
| **Kong Gateway** | http://localhost:8000 | API Gateway endpoint |
| **Kong Admin** | http://localhost:8001 | Kong administration API |
| **HAProxy Stats** | http://localhost:8080/stats | Load balancer statistics |
| **MongoDB** | mongodb://localhost:27017 | Database connection |

### 📋 API Endpoints

| Method | Endpoint | Description | Access |
|--------|----------|-------------|---------|
| `GET` | `/products` | List all products | Public |
| `GET` | `/products/{uuid}` | Get product by UUID | Public |
| `POST` | `/products/{uuid}/affiliate` | Register affiliate | Public |
| `DELETE` | `/products/{uuid}` | Delete product | Internal only |

> [!NOTE]
> **Security Demonstration**: The `DELETE` endpoint and `/admin` routes are blocked externally by NGINX to demonstrate security best practices.

### 🖼️ Educational URLs

```bash
# Product listing through complete architecture
curl http://localhost:8080/api/products

# Direct Kong Gateway access
curl http://localhost:8000/products

# Static image serving (cached by NGINX)
curl http://localhost:8080/images/digital-marketing-course.jpg

# Admin panel (blocked externally - returns error)
curl http://localhost:8080/admin
```

## 🛠️ Development Commands

### Service Management
```bash
# Restart only API instances
make dev-restart-apis

# Show API logs only
make dev-logs

# Check detailed health status
make health
```

### Database Operations
```bash
# Connect to MongoDB as application user
make db-connect

# Show database status and document count
make db-status
```

### Testing and Monitoring
```bash
# Test endpoints through architecture layers
make test-endpoints

# Inspect Docker networks
make network-inspect
```

## 🔧 Troubleshooting

> [!CAUTION]
> **Common Issues**: Most problems are related to port conflicts, service dependencies, or Docker resource limits. Follow the troubleshooting steps below.

### Common Issues and Solutions

#### 🚨 Services Not Starting

**Problem**: Services fail to start or remain unhealthy

**Solutions**:
```bash
# Check service status
make status

# View detailed logs
make logs

# Check specific service health
docker compose ps
docker compose logs <service-name>

# Restart specific service
docker compose restart <service-name>
```

#### 🚨 Port Conflicts

**Problem**: "Port already in use" errors

> [!WARNING]
> **Port Conflicts**: This project uses ports 80, 8000, 8001, 8080, and 27017. Make sure these ports are available.

**Solutions**:
```bash
# Check what's using the ports
lsof -i :80    # NGINX
lsof -i :8000  # Kong
lsof -i :8080  # HAProxy
lsof -i :27017 # MongoDB

# Stop conflicting services
sudo systemctl stop nginx    # If system NGINX is running
sudo systemctl stop apache2  # If Apache is running

# Or change ports in docker-compose.yml
```

#### 🚨 Database Connection Issues

**Problem**: API can't connect to MongoDB

**Solutions**:
```bash
# Check MongoDB health
docker exec mongodb mongosh --eval "db.adminCommand('ping')"

# Verify database initialization
make db-status

# Check MongoDB logs
docker compose logs mongodb

# Recreate database with fresh data
docker compose down -v
make start
```

#### 🚨 Kong Gateway Issues

**Problem**: Kong returns 500 errors or won't start

**Solutions**:
```bash
# Check Kong configuration
docker compose logs kong

# Verify Kong health
docker exec kong kong health

# Check Kong admin API
curl http://localhost:8001/status

# Validate Kong configuration
docker exec kong kong config -c /kong/declarative/kong.yml check
```

#### 🚨 Load Balancer Issues

**Problem**: HAProxy can't reach API instances

**Solutions**:
```bash
# Check HAProxy stats
curl http://localhost:8080/stats

# Verify API instances are healthy
make health

# Check HAProxy logs
docker compose logs haproxy

# Test direct API access
curl http://localhost:8080/products
```

#### 🚨 NGINX Proxy Issues

**Problem**: Frontend not accessible or 502 errors

**Solutions**:
```bash
# Check NGINX configuration
docker compose logs nginx

# Test NGINX health endpoint
curl http://localhost/health

# Verify frontend service is running
docker compose ps frontend

# Check static file serving
ls -la proxy/images/
```

### 🔍 Debugging Commands

```bash
# Show all container statuses
docker compose ps

# Follow logs for specific service
docker compose logs -f <service-name>

# Execute commands inside containers
docker exec -it <container-name> bash

# Check container resource usage
docker stats

# Inspect container configuration
docker inspect <container-name>

# Check network connectivity between containers
docker exec <container1> ping <container2>
```

### 🧹 Reset Everything

> [!CAUTION]
> **Destructive Operation**: The clean command will remove all containers, images, and volumes. Use with caution.

If you encounter persistent issues:

```bash
# Complete cleanup and restart
make clean
make start

# Or manual cleanup
docker compose down -v --rmi all
docker system prune -f
make start
```

### 📊 Monitoring and Logs

```bash
# Real-time service monitoring
watch -n 2 'docker compose ps'

# Aggregate logs with timestamps
docker compose logs -f -t

# Filter logs by service
docker compose logs -f nginx kong haproxy

# Export logs for analysis
docker compose logs > system.log 2>&1
```

## 🎯 Educational Concepts Demonstrated

> [!NOTE]
> **Learning Objectives**: This project demonstrates key concepts in modern software architecture and DevOps practices.

### 1. **Microservices Architecture**
- Service decomposition and independence
- Inter-service communication patterns
- Service discovery and registration

### 2. **Load Balancing and High Availability**
- Horizontal scaling with multiple API instances
- Health checks and automatic failover
- Traffic distribution algorithms

### 3. **API Gateway Pattern**
- Centralized API management
- Cross-cutting concerns (rate limiting, authentication)
- Request/response transformation

### 4. **Reverse Proxy and Caching**
- Static content optimization
- Request routing and SSL termination
- Security through access control

### 5. **Containerization and Orchestration**
- Docker multi-stage builds
- Service dependencies and health checks
- Network isolation and communication

### 6. **Database Design and Security**
- Application-specific database users
- Data initialization and seeding
- Connection string security

## 📚 Additional Resources

> [!TIP]
> **Further Learning**: Explore these official documentation resources to deepen your understanding of each technology.

- [Docker Compose Documentation](https://docs.docker.com/compose/)
- [NGINX Configuration Guide](https://nginx.org/en/docs/beginners_guide.html)
- [Kong Gateway Documentation](https://docs.konghq.com/gateway/)
- [HAProxy Configuration Manual](https://www.haproxy.org/download/2.8/doc/configuration.txt)
- [Spring Boot Reference](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [React Documentation](https://react.dev/)
- [MongoDB Manual](https://docs.mongodb.com/manual/)

## 🤝 Contributing

> [!NOTE]
> **Educational Focus**: This project welcomes contributions that enhance its educational value and demonstrate best practices.

This is an educational project. Feel free to:
- Experiment with different configurations
- Add new services or components
- Improve documentation and examples
- Share your learning experiences

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

> [!IMPORTANT]
> **Educational Use**: This project is designed for educational and learning purposes. While it demonstrates production-ready patterns, additional security and performance considerations would be needed for actual production deployment.
