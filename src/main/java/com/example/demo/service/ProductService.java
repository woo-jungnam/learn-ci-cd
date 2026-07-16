package com.example.demo.service;

import com.example.demo.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();

    public ProductService() {
        // Initial mock data
        products.add(new Product("1", "Laptop Dell", 1500.0, 10));
        products.add(new Product("2", "iPhone 15", 1000.0, 15));
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Optional<Product> getProductById(String id) {
        return products.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public Product addProduct(Product product) {
        if (product.getPrice() <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0");
        }
        if (product.getQuantity() < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty");
        }
        products.add(product);
        return product;
    }

    public double calculateTotalInventoryValue() {
        return products.stream()
                .mapToDouble(p -> p.getPrice() * p.getQuantity())
                .sum();
    }

    public double applyDiscount(String productId, String discountCode) {
        Product product = getProductById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));

        double discountPercentage = 0.0;
        if ("PROMO10".equalsIgnoreCase(discountCode)) {
            discountPercentage = 0.10; // 10% discount
        } else if ("PROMO20".equalsIgnoreCase(discountCode)) {
            discountPercentage = 0.20; // 20% discount
        }

        return product.getPrice() * (1 - discountPercentage);
    }
}
