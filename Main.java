import com.ecommerce.Customer;
import com.ecommerce.Product;
import com.ecommerce.orders.Order;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    // specific static list to act as our store's inventory
    private static List<Product> inventory = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // 1. Initialize Store Data (Pre-loading some products so there is something to browse)
        initializeInventory();

        System.out.println("Welcome to the E-Commerce System!");
        
        // 2. Create a Customer Profile (Simple setup for the user)
        System.out.print("Please enter your name to begin shopping: ");
        String name = scanner.nextLine();
        Customer currentCustomer = new Customer(1, name);
        System.out.println("Hello, " + currentCustomer.getName() + "! ID: " + currentCustomer.getCustomerID());

        boolean isRunning = true;

        // 3. Interactive Menu Loop
        while (isRunning) {
            printMenu();
            int choice = getIntInput();

            switch (choice) {
                case 1 -> browseProducts();
                case 2 -> addToCart(currentCustomer);
                case 3 -> viewCart(currentCustomer);
                case 4 -> placeOrder(currentCustomer);
                case 5 -> {
                    System.out.println("Thank you for shopping with us. Goodbye!");
                    isRunning = false;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    // --- Helper Methods ---

    private static void printMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Browse Products");
        System.out.println("2. Add Product to Cart");
        System.out.println("3. View Shopping Cart");
        System.out.println("4. Place Order");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void initializeInventory() {
        inventory.add(new Product(101, "Laptop", 800.00));
        inventory.add(new Product(102, "Smartphone", 500.00));
        inventory.add(new Product(103, "Headphones", 50.00));
        inventory.add(new Product(104, "Monitor", 150.00));
        inventory.add(new Product(105, "Keyboard", 30.00));
    }

    private static void browseProducts() {
        System.out.println("\n--- PRODUCT CATALOG ---");
        System.out.printf("%-5s %-20s %-10s%n", "ID", "Name", "Price");
        System.out.println("-------------------------------------");
        for (Product p : inventory) {
            System.out.printf("%-5d %-20s $%-9.2f%n", p.getProductID(), p.getName(), p.getPrice());
        }
    }

    private static void addToCart(Customer customer) {
        browseProducts(); // Show products first so they know the IDs
        System.out.print("\nEnter the Product ID to add: ");
        int pid = getIntInput();

        Product selected = null;
        for (Product p : inventory) {
            if (p.getProductID() == pid) {
                selected = p;
                break;
            }
        }

        if (selected != null) {
            customer.addProductToCart(selected);
        } else {
            System.out.println("Error: Product with ID " + pid + " not found.");
        }
    }

    private static void viewCart(Customer customer) {
        System.out.println("\n--- YOUR CART ---");
        List<Product> cart = customer.getShoppingCart();
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
        } else {
            for (Product p : cart) {
                System.out.println("- " + p.getName() + " ($" + p.getPrice() + ")");
            }
            System.out.printf("Total Cost: $%.2f%n", customer.calculateTotal());
        }
    }

    private static void placeOrder(Customer customer) {
        try {
            // The Customer class handles the logic of moving items from cart to order
            Order newOrder = customer.placeOrder();
            System.out.println("\nSuccess! Order placed successfully.");
            
            // Display the order summary using the Order class method
            newOrder.generateOrderSummary();
            
            // Simulate status update
            newOrder.updateStatus("Processing");
            
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    // Helper to handle input mismatch exceptions easily
    private static int getIntInput() {
        try {
            int input = Integer.parseInt(scanner.nextLine());
            return input;
        } catch (NumberFormatException e) {
            return -1; // Return invalid ID for error handling
        }
    }
}