package com.ecommerce.orders;

import com.ecommerce.Customer;
import com.ecommerce.Product;
import java.util.List;

/**
 * Represents a finalized order.
 * Located in com.ecommerce.orders package.
 */
public class Order {
    private final int orderID;
    private final Customer customer;
    private List<Product> products;
    private double orderTotal;
    private String status;

    // Constructor
    public Order(int orderID, Customer customer, List<Product> products) {
        this.orderID = orderID;
        this.customer = customer;
        this.products = products;
        this.status = "Pending"; // Default status
        this.orderTotal = calculateOrderTotal();
    }

    // Internal method to calculate total based on products list
    private double calculateOrderTotal() {
        double sum = 0;
        for (Product p : products) {
            sum += p.getPrice();
        }
        return sum;
    }

    // Method to update order status
    public void updateStatus(String newStatus) {
        this.status = newStatus;
        System.out.println("Order #" + orderID + " status updated to: " + status);
    }

    // Method to generate summary
    public void generateOrderSummary() {
        System.out.println("\n========== ORDER SUMMARY ==========");
        System.out.println("Order ID: " + orderID);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Status:   " + status);
        System.out.println("-----------------------------------");
        System.out.println("Items:");
        for (Product p : products) {
            System.out.println(" - " + p.getName() + ": $" + String.format("%.2f", p.getPrice()));
        }
        System.out.println("-----------------------------------");
        System.out.printf("TOTAL:    $%.2f%n", orderTotal);
        System.out.println("===================================");
    }
    
    // Getters
    public int getOrderID() { return orderID; }
}