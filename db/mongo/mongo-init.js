// Configure MongoDB to only show errors and our logs
db.adminCommand({
    setParameter: 1,
    logLevel: 1, // Only show errors
    quiet: true  // Suppress MongoDB startup messages
});

// Helper function for timestamped logging with status
function log(message, status = 'INFO') {
    const timestamp = new Date().toISOString();
    print(`[${timestamp}] [${status}] ${message}`);
}

// Function to check if operation was successful
function checkOperation(operation, successMessage, errorMessage) {
    try {
        const result = operation();
        log(successMessage);
        return true;
    } catch (e) {
        log(`${errorMessage}: ${e.message}`, 'ERROR');
        return false;
    }
}

// Helper function to generate UUID
function generateUUID() {
    return 'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g, function(c) {
        var r = Math.random() * 16 | 0, v = c == 'x' ? r : (r & 0x3 | 0x8);
        return v.toString(16);
    });
}

// Main initialization function
function initializeDatabase() {
    let success = true;
    
    log('Starting Products API MongoDB initialization script');
    
    // Switch to products database
    success = checkOperation(
        () => db = db.getSiblingDB('products'),
        'Successfully switched to products database',
        'Failed to switch to products database'
    ) && success;

    // Create collections
    const collections = ['products', 'affiliates'];
    
    collections.forEach(collection => {
        success = checkOperation(
            () => db.createCollection(collection),
            `Successfully created collection: ${collection}`,
            `Failed to create collection: ${collection}`
        ) && success;
    });

    // Insert sample products only if no product document exists
    success = checkOperation(
        () => {
            const existing = db.products.findOne({ name: "Digital Marketing Course" });
            if (!existing) {
                return db.products.insertMany([
                    {
                        "_class": "com.example.products.entity.ProductEntity",
                        "uuid": generateUUID(),
                        "name": "Digital Marketing Course",
                        "description": "Complete digital marketing course covering SEO, social media, and paid advertising strategies",
                        "price": 299.99,
                        "commission": 0.15,
                        "imageUrl": "/images/digital-marketing-course.jpg",
                        "dateCreated": new Date(),
                        "lastUpdated": new Date(),
                        "version": 0
                    },
                    {
                        "_class": "com.example.products.entity.ProductEntity",
                        "uuid": generateUUID(),
                        "name": "Web Development Bootcamp",
                        "description": "Full-stack web development bootcamp with React, Node.js, and MongoDB",
                        "price": 499.99,
                        "commission": 0.18,
                        "imageUrl": "/images/web-dev-bootcamp.jpg",
                        "dateCreated": new Date(),
                        "lastUpdated": new Date(),
                        "version": 0
                    },
                    {
                        "_class": "com.example.products.entity.ProductEntity",
                        "uuid": generateUUID(),
                        "name": "Data Science Fundamentals",
                        "description": "Introduction to data science with Python, pandas, and machine learning basics",
                        "price": 399.99,
                        "commission": 0.12,
                        "imageUrl": "/images/data-science-fundamentals.jpg",
                        "dateCreated": new Date(),
                        "lastUpdated": new Date(),
                        "version": 0
                    },
                    {
                        "_class": "com.example.products.entity.ProductEntity",
                        "uuid": generateUUID(),
                        "name": "Mobile App Development",
                        "description": "Learn to build mobile apps with React Native for iOS and Android",
                        "price": 349.99,
                        "commission": 0.16,
                        "imageUrl": "/images/mobile-app-dev.jpg",
                        "dateCreated": new Date(),
                        "lastUpdated": new Date(),
                        "version": 0
                    },
                    {
                        "_class": "com.example.products.entity.ProductEntity",
                        "uuid": generateUUID(),
                        "name": "Cloud Architecture Masterclass",
                        "description": "Master cloud architecture with AWS, Docker, and Kubernetes",
                        "price": 599.99,
                        "commission": 0.19,
                        "imageUrl": "/images/cloud-architecture.jpg",
                        "dateCreated": new Date(),
                        "lastUpdated": new Date(),
                        "version": 0
                    },
                    {
                        "_class": "com.example.products.entity.ProductEntity",
                        "uuid": generateUUID(),
                        "name": "UI/UX Design Course",
                        "description": "Complete UI/UX design course with Figma, user research, and prototyping",
                        "price": 249.99,
                        "commission": 0.14,
                        "imageUrl": "/images/ui-ux-design.jpg",
                        "dateCreated": new Date(),
                        "lastUpdated": new Date(),
                        "version": 0
                    }
                ]);
            }
            return { insertedCount: 0 }; // Return dummy result if no insert happened
        },
        'Successfully inserted sample product data',
        'Failed to insert sample product data'
    ) && success;

    // Create indexes for better performance
    success = checkOperation(
        () => {
            // Index for UUID queries (primary key)
            db.products.createIndex({ "uuid": 1 }, { unique: true });
            
            // Index for name field (matches @Indexed annotation in ProductEntity)
            // Educational: This matches the @Indexed annotation on the name field
            // Reference: https://docs.spring.io/spring-data/mongodb/docs/current/reference/html/#mongo.core.index-annotation
            db.products.createIndex({ "name": 1 });
            
            // Text index for name and description searches
            // Educational: Enables full-text search capabilities
            // Reference: https://docs.mongodb.com/manual/core/index-text/
            db.products.createIndex({ "name": "text", "description": "text" });
            
            // Index for price queries (for filtering and sorting)
            db.products.createIndex({ "price": 1 });
            
            // Index for commission queries (for affiliate filtering)
            db.products.createIndex({ "commission": 1 });
            
            // Index for date queries (for temporal filtering)
            db.products.createIndex({ "dateCreated": 1 });
            db.products.createIndex({ "lastUpdated": 1 });
            
            // Compound index for price and commission (for complex queries)
            // Educational: Compound indexes support queries on multiple fields
            // Reference: https://docs.mongodb.com/manual/core/index-compound/
            db.products.createIndex({ "price": 1, "commission": 1 });
            
            // Compound index for affiliate queries
            db.affiliates.createIndex({ "productUuid": 1, "affiliateEmail": 1 }, { unique: true });
            
            return true;
        },
        'Successfully created database indexes including @Indexed fields',
        'Failed to create database indexes'
    ) && success;

    // Create application user with specific permissions
    // MongoDB user management: https://docs.mongodb.com/manual/tutorial/create-users/
    success = checkOperation(
        () => db.createUser({
            user: "products_app",
            pwd: "products_secure_2024",
            roles: [
                {
                    role: "readWrite",
                    db: "products"
                },
                {
                    role: "dbAdmin",  // Allow index management
                    db: "products"
                }
            ]
        }),
        'Successfully created products_app user with readWrite and dbAdmin roles',
        'Failed to create products_app user (user may already exist)'
    ) && success;

    if (success) {
        log('Products API initialization script completed successfully', 'SUCCESS');
        quit(0);
    } else {
        log('Products API initialization script completed with errors', 'ERROR');
        quit(1);
    }
}

// Execute initialization
try {
    initializeDatabase();
} catch (e) {
    log(`Fatal error during initialization: ${e.message}`, 'CRITICAL');
    quit(1);
}

// Show sample data
log('Sample products in database:');
db.products.find({}, { 
    name: 1, 
    price: 1, 
    commission: 1, 
    imageUrl: 1 
}).forEach(printjson);
