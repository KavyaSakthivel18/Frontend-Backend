package com.amazonlike.config;

import com.amazonlike.entity.Product;
import com.amazonlike.repository.ProductRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {
    
    private static final Logger logger = LogManager.getLogger(DataInitializer.class);
    
    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {
            logger.info("Initializing database with sample products...");
            
            // Electronics
            createProduct("Laptop Pro 15", 
                "High-performance laptop with 16GB RAM, 512GB SSD, Intel i7 processor", 
                new BigDecimal("1299.99"), 50, "Electronics",
                "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=400");
            
            createProduct("Wireless Mouse", 
                "Ergonomic wireless mouse with precision tracking", 
                new BigDecimal("29.99"), 100, "Electronics",
                "https://images.unsplash.com/photo-1527814050087-3793815479db?w=400");
            
            createProduct("Mechanical Keyboard", 
                "RGB mechanical keyboard with Cherry MX switches", 
                new BigDecimal("89.99"), 75, "Electronics",
                "https://images.unsplash.com/photo-1541140532154-b024d705b90a?w=400");
            
            createProduct("Smartphone X", 
                "Latest smartphone with 128GB storage, 48MP camera", 
                new BigDecimal("799.99"), 30, "Electronics",
                "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=400");
            
            createProduct("Bluetooth Headphones", 
                "Noise-cancelling wireless headphones with 30-hour battery", 
                new BigDecimal("199.99"), 60, "Electronics",
                "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400");
            
            // Clothing
            createProduct("Cotton T-Shirt", 
                "Comfortable 100% cotton t-shirt, available in multiple colors", 
                new BigDecimal("19.99"), 200, "Clothing",
                "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=400");
            
            createProduct("Denim Jeans", 
                "Classic fit denim jeans, durable and stylish", 
                new BigDecimal("49.99"), 150, "Clothing",
                "https://images.unsplash.com/photo-1542272604-787c3835535d?w=400");
            
            createProduct("Running Shoes", 
                "Lightweight running shoes with cushioned sole", 
                new BigDecimal("79.99"), 80, "Clothing",
                "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400");
            
            // Books
            createProduct("The Great Novel", 
                "Bestselling fiction novel by acclaimed author", 
                new BigDecimal("14.99"), 120, "Books",
                "https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=400");
            
            createProduct("Programming Guide", 
                "Comprehensive guide to modern programming practices", 
                new BigDecimal("39.99"), 90, "Books",
                "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=400");
            
            // Home
            createProduct("Coffee Maker", 
                "Programmable coffee maker with thermal carafe", 
                new BigDecimal("59.99"), 40, "Home",
                "https://images.unsplash.com/photo-1517487881594-2787fef5ebf7?w=400");
            
            createProduct("Desk Lamp", 
                "LED desk lamp with adjustable brightness", 
                new BigDecimal("34.99"), 70, "Home",
                "https://images.unsplash.com/photo-1507473885765-e6ed557f8142?w=400");
            
            createProduct("Throw Pillow Set", 
                "Set of 2 decorative throw pillows", 
                new BigDecimal("24.99"), 100, "Home",
                "https://images.unsplash.com/photo-1584100936595-c0654b8f5f5a?w=400");
            
            // Sports
            createProduct("Yoga Mat", 
                "Non-slip yoga mat with carrying strap", 
                new BigDecimal("29.99"), 60, "Sports",
                "https://images.unsplash.com/photo-1601925260368-ae2f83cf8b7f?w=400");
            
            createProduct("Dumbbell Set", 
                "Adjustable dumbbell set, 5-50 lbs per dumbbell", 
                new BigDecimal("149.99"), 25, "Sports",
                "https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=400");
            
            // Toys
            createProduct("Building Blocks Set", 
                "Educational building blocks for children", 
                new BigDecimal("39.99"), 50, "Toys",
                "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=400");
            
            createProduct("Remote Control Car", 
                "RC car with 2.4GHz remote control", 
                new BigDecimal("49.99"), 35, "Toys",
                "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=400");
            
            logger.info("Database initialization completed. Created {} products.", productRepository.count());
        } else {
            logger.info("Database already contains products. Skipping initialization.");
        }
    }
    
    private void createProduct(String name, String description, BigDecimal price, 
                               Integer stockQuantity, String category, String imageUrl) {
        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setStockQuantity(stockQuantity);
        product.setCategory(category);
        product.setImageUrl(imageUrl);
        product.setRating(new BigDecimal("4.5"));
        product.setReviewCount(100);
        productRepository.save(product);
    }
}
