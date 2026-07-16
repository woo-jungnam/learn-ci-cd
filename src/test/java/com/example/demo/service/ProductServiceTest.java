package com.example.demo.service;

import com.example.demo.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService();
    }

    @Test
    void testGetAllProducts() {
        List<Product> list = productService.getAllProducts();
        assertEquals(2, list.size());
    }

    @Test
    void testAddProduct_Success() {
        Product p = new Product("3", "Keyboard", 50.0, 5);
        Product created = productService.addProduct(p);
        assertNotNull(created);
        assertEquals("Keyboard", created.getName());
        assertEquals(3, productService.getAllProducts().size());
    }

    @Test
    void testAddProduct_InvalidPrice_ThrowsException() {
        Product p = new Product("3", "Invalid Price Product", -10.0, 5);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            productService.addProduct(p);
        });
        assertEquals("Price must be greater than 0", exception.getMessage());
    }

    @Test
    void testAddProduct_InvalidQuantity_ThrowsException() {
        Product p = new Product("3", "Invalid Qty Product", 10.0, -1);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            productService.addProduct(p);
        });
        assertEquals("Quantity cannot be negative", exception.getMessage());
    }

    @Test
    void testCalculateTotalInventoryValue() {
        // Laptop: 1500 * 10 = 15000
        // iPhone: 1000 * 15 = 15000
        // Total = 30000
        double total = productService.calculateTotalInventoryValue();
        assertEquals(30000.0, total);
    }

    @Test
    void testApplyDiscount_Promo10() {
        // Laptop Dell price is 1500.0. PROMO10 is 10% discount -> 1350.0
        double discountedPrice = productService.applyDiscount("1", "PROMO10");
        assertEquals(1350.0, discountedPrice);
    }

    @Test
    void testApplyDiscount_Promo20() {
        // iPhone 15 price is 1000.0. PROMO20 is 20% discount -> 800.0
        double discountedPrice = productService.applyDiscount("2", "PROMO20");
        assertEquals(800.0, discountedPrice);
    }
}
