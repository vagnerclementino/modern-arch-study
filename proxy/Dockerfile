# NGINX Dockerfile for Scalable Architecture Study
# Reference: https://hub.docker.com/_/nginx

FROM nginx:alpine

# Create cache directory for NGINX proxy caching
RUN mkdir -p /var/cache/nginx && \
    chown -R nginx:nginx /var/cache/nginx

# Copy product images to NGINX html directory
# Images will be served statically by NGINX
COPY images/ /usr/share/nginx/html/images/

# Copy custom error pages
# Creative themed error pages for better UX
COPY error-pages/ /usr/share/nginx/html/error-pages/

# Install curl for health checks
RUN apk add --no-cache curl

# Set proper permissions for images and error pages
RUN chown -R nginx:nginx /usr/share/nginx/html/images && \
    chown -R nginx:nginx /usr/share/nginx/html/error-pages

EXPOSE 80

# Health check
HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
    CMD curl -f http://localhost/nginx-health || exit 1

CMD ["nginx", "-g", "daemon off;"]
