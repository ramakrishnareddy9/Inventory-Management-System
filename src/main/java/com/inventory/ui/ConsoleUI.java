package com.inventory.ui;

import com.inventory.model.Product;
import com.inventory.service.ProductService;
import java.util.Scanner;

public class ConsoleUI {
    private final ProductService service;
    private final Scanner scanner;

    public ConsoleUI(ProductService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            System.out.println("\n--- Inventory Management System ---");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Update Product");
            System.out.println("4. Remove Product");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    viewProducts();
                    break;
                case 3:
                    updateProduct();
                    break;
                case 4:
                    removeProduct();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void addProduct() {
        try {
            System.out.print("Enter Product ID: ");
            String id = scanner.nextLine();
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Category: ");
            String category = scanner.nextLine();
            System.out.print("Enter Quantity: ");
            int quantity = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter Price: ");
            double price = Double.parseDouble(scanner.nextLine());

            Product product = new Product(id, name, category, quantity, price);
            service.addProduct(product);
            System.out.println("Product added successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewProducts() {
        System.out.println("\n--- Product List ---");
        System.out.printf("%-10s %-20s %-15s %-10s %-10s%n", "ID", "Name", "Category", "Qty", "Price");
        for (Product p : service.getAllProducts()) {
            System.out.printf("%-10s %-20s %-15s %-10d %-10.2f%n",
                    p.getId(), p.getName(), p.getCategory(), p.getQuantity(), p.getPrice());
        }
    }

    private void updateProduct() {
        try {
            System.out.print("Enter Product ID to update: ");
            String id = scanner.nextLine();

            // Check if exists first to show current details or error early
            Product existing = service.getProduct(id);

            System.out.print("Enter New Name (current: " + existing.getName() + "): ");
            String name = scanner.nextLine();
            if (name.isEmpty())
                name = existing.getName();

            System.out.print("Enter New Category (current: " + existing.getCategory() + "): ");
            String category = scanner.nextLine();
            if (category.isEmpty())
                category = existing.getCategory();

            System.out.print("Enter New Quantity (current: " + existing.getQuantity() + "): ");
            String qtyStr = scanner.nextLine();
            int quantity = qtyStr.isEmpty() ? existing.getQuantity() : Integer.parseInt(qtyStr);

            System.out.print("Enter New Price (current: " + existing.getPrice() + "): ");
            String priceStr = scanner.nextLine();
            double price = priceStr.isEmpty() ? existing.getPrice() : Double.parseDouble(priceStr);

            Product updated = new Product(id, name, category, quantity, price);
            service.updateProduct(updated);
            System.out.println("Product updated successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void removeProduct() {
        try {
            System.out.print("Enter Product ID to remove: ");
            String id = scanner.nextLine();
            service.deleteProduct(id);
            System.out.println("Product removed successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
