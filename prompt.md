# Scalable Local Study Project: Proxy, API Gateway, Load Balancer with Docker Compose and Makefile

## Context
Create a fully local, educational project demonstrating a scalable architecture with NGINX as reverse proxy, Kong Gateway 3.x with Redis-based rate limiting, HAProxy load balancer, a React 19 SPA frontend, and a Java 25 Spring Boot 3.5.6 + MongoDB 8 backend.

## Requirements

### Frontend (/app)
- React 19 + Tailwind + React Router + Typescript + Node 22
- SPA compiled with Webpack, served via NGINX on port 80
- Displays a public product listing for digital products available for affiliate promotion
- Each product has: name, description, price, commission (decimal between 0 <= commission < 0.2), imageUrl (URL served and cached by NGINX)
- Route `/admin` must be accessible only internally; external requests for `/admin` return error (blocked by NGINX)
- All entities, methods, classes, and routes use English naming conventions

### Backend (/api)
- Java 25, Spring Boot 3.5.6, MongoDB 8
- Exposes REST API on port 8080 with Swagger
- Endpoints:
  - `GET /products` — list all products
  - `GET /products/{uuid}` — get product by UUID
  - `POST /products/{uuid}/affiliate` — register an affiliate for a product
  - `DELETE /products/{uuid}` — delete product (accessible only internally, blocked externally by NGINX)
- Three instances of this backend running, behind HAProxy load balancer

### NGINX Proxy (/proxy)
- Serves SPA on port 80
- Caches product images served under `/images/`
- Blocks external access to `/admin` route and `DELETE /products/{uuid}` endpoint

### Kong API Gateway (/gateway)
- Exposes backend REST APIs on port 8000 only through the gateway
- Plugin: rate limiting configured via Redis backend
- Ensures only authorized and rate-limited access to APIs

### HAProxy Load Balancer (/lb)
- Balances traffic across three backend API instances on port 8080
- Health checks enabled to monitor instance availability

### Project Structure
```

/app       \# Frontend SPA source code
/api       \# Backend API source code
/proxy     \# NGINX config files
/gateway   \# Kong config and Redis plugin setup
/lb        \# HAProxy config files
/docs      \# PlantUML diagrams (C4)
/docker-compose.yml
/Makefile
/README.md

```

### Execution
- One command `make run` must start the entire stack locally
- SPA available on port 80, APIs accessible only on port 8000 via Kong
- Internal-only routes (`/admin` frontend, `DELETE` backend) must return error when accessed externally
- All naming (entities, methods, endpoints) must be in English

### Documentation - README.md must include
- Descriptions explaining each component's role and benefit (NGINX, Kong, HAProxy, React SPA, Spring Boot API)
- Architectural flow: Client → NGINX → SPA → Kong API Gateway → HAProxy → API backend
- Explanation of how NGINX caches product images and restricts sensitive routes
- Kong gateway’s rate limiting implementation with Redis
- HAProxy’s load balancing and health check benefits
- Instructions on running, testing access control (internal vs external), and how to interact with the frontend and API
- Example of error messages for blocked `/admin` and `DELETE` endpoint access
- **Mermaid sequence diagram embedded directly in README.md** displaying the request flow from Client through all components *(example template included below)*
- PlantUML C4 diagrams in `/docs` illustrating:
   1. Simple Traditional Architecture: Client → SPA → Single API instance
   2. Scalable Architecture: Client → NGINX → SPA → Kong API Gateway → HAProxy → Multiple API backend instances

### Mermaid Sequence Diagram example to include in README.md:
```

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
  Kong->>HAProxy: GET /products
  HAProxy->>API: GET /products
  API-->>HAProxy: Products JSON (including imageUrl)
  HAProxy-->>Kong: Products JSON
  Kong-->>SPA: Products JSON
  SPA-->>Client: Render product list
```

Please we should create a brach for this code using gihub action and commit
every chante as atomic commit. At end open a PR with all changes and a complete
description.
