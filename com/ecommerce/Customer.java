package com.ecommerce;

import com.ecommerce.orders.Order; // Importing Order to create one
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer with a shopping cart.
 */
public class Customer {
    private int customerID;
    private String name;
    private List<Product> shoppingCart;

    // Constructor
    public Customer(int customerID, String name) {
        if (customerID <= 0) {
            throw new IllegalArgumentException("Error: Customer ID must be positive.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Customer name cannot be empty.");
        }
        
        this.customerID = customerID;
        this.name = name;
        this.shoppingCart = new ArrayList<>();
    }

    // Add product to cart
    public void addProductToCart(Product product) {
        if (product != null) {
            shoppingCart.add(product);
            System.out.println(product.getName() + " added to " + this.name + "'s cart.");
        } else {
            System.out.println("Error: Cannot add null product.");
        }
    }

    // Remove product from cart
    public void removeProductFromCart(Product product) {
        if (shoppingCart.remove(product)) {
            System.out.println(product.getName() + " removed from cart.");
        } else {
            System.out.println("Product not found in cart.");
        }
    }

    // Calculate total cost of cart
    public double calculateTotal() {
        double total = 0.0;
        for (Product p : shoppingCart) {
            total += p.getPrice();
        }
        return total;
    }

    // Place an order
    // This creates an Order object using the current state of the cart
    public Order placeOrder() {
        if (shoppingCart.isEmpty()) {
            throw new IllegalStateException("Error: Cannot place order. Shopping cart is empty.");
        }
        
        // Create a new order instance
        // For simulation, we generate a random Order ID
        int generatedOrderID = (int) (Math.random() * 10000);
        Order newOrder = new Order(generatedOrderID, this, new ArrayList<>(shoppingCart));
        
        // Clear the cart after placing order
        shoppingCart.clear();
        
        return newOrder;
    }

    // Getters
    public int getCustomerID() {
        return customerID;
    }

    public String getName() {
        return name;
    }
    
    public List<Product> getShoppingCart() {
        return shoppingCart;
    }
    
    @Override
    public String toString() {
        return "Customer: " + name + " (ID: " + customerID + ")";
    }
}