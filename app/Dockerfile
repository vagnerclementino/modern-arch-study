# Simple Dockerfile for pre-built React app
# Reference: https://hub.docker.com/_/nginx

FROM nginx:alpine

# Copy pre-built React app to nginx html directory
# Build should be generated externally with: npm run build
COPY build/ /usr/share/nginx/html/

# Install curl for health checks
RUN apk add --no-cache curl

# Expose port 80
EXPOSE 80

# Health check
HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
    CMD curl -f http://localhost/ || exit 1

CMD ["nginx", "-g", "daemon off;"]
