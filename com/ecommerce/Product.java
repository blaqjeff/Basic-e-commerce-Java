package com.ecommerce;

/**
 * Represents a product in the e-commerce store.
 */
public class Product {
    private int productID;
    private String name;
    private double price;

    // Constructor
    public Product(int productID, String name, double price) {
        // Input Validation
        if (productID <= 0) {
            throw new IllegalArgumentException("Error: Product ID must be positive.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Product name cannot be empty.");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Error: Price cannot be negative.");
        }

        this.productID = productID;
        this.name = name;
        this.price = price;
    }

    // Getters and Setters
    public int getProductID() {
        return productID;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            System.out.println("Error: Cannot set a negative price.");
            return;
        }
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | %-20s | $%.2f", productID, name, price);
    }
}