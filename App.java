package com.mycompany.ra;

import java.util.ArrayList;
import java.util.Scanner;

public class App {
    static Scanner input = new Scanner(System.in);
    static ArrayList<Product> productsInventory = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("Bright Future Technologies");

        String choice = "";
        while (!choice.equals("6")) {
            displayMenu();
            choice = input.nextLine();

            if (choice.equals("1")) {
                captureProduct();
            } else if (choice.equals("2")) {
                searchProduct();
            } else if (choice.equals("3")) {
                updateProduct();
            } else if (choice.equals("4")) {
                deleteProduct();
            } else if (choice.equals("5")) {
                printReport();
            } else if (choice.equals("6")) {
                System.out.println("Exiting Application...");
            } else {
                System.out.println("Invalid option, please try again.");
            }
        }
    }

    public static void displayMenu() {
        System.out.println("\nMain Menu");
        System.out.println("1. Capture Product");
        System.out.println("2. Search Product");
        System.out.println("3. Update Product");
        System.out.println("4. Delete Product");
        System.out.println("5. Print Report");
        System.out.println("6. Exit");
        System.out.print("Select an option: ");
    }

    public static void captureProduct() {
        System.out.print("Enter product code: ");
        String code = input.nextLine();

        System.out.print("Enter product name: ");
        String name = input.nextLine();

        System.out.print("Enter category: ");
        String category = input.nextLine();

        System.out.print("Enter warranty (6 months / 2 years): ");
        String warranty = input.nextLine();

        System.out.print("Enter price: ");
        double price = input.nextDouble();

        System.out.print("Enter stock level: ");
        int stock = input.nextInt();
        input.nextLine(); // clear buffer

        System.out.print("Enter supplier: ");
        String supplier = input.nextLine();

        Product p = new Product(code, name, category, warranty, price, stock, supplier);
        productsInventory.add(p);

        System.out.println("Product added successfully!");
    }

    public static void searchProduct() {
        System.out.print("Enter product code to search: ");
        String code = input.nextLine();

        boolean found = false;
        for (Product p : productsInventory) {
            if (p.getCode().equals(code)) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Product not found.");
        }
    }

    public static void updateProduct() {
        System.out.print("Enter product code to update: ");
        String code = input.nextLine();

        boolean found = false;
        for (Product p : productsInventory) {
            if (p.getCode().equals(code)) {
                System.out.print("Enter new price: ");
                double newPrice = input.nextDouble();

                System.out.print("Enter new stock level: ");
                int newStock = input.nextInt();
                input.nextLine(); // clear buffer

                p.setPrice(newPrice);
                p.setQuantity(newStock);

                System.out.println("Product updated successfully!");
                found = true;
            }
        }
        if (!found) {
            System.out.println("Product not found.");
        }
    }

    public static void deleteProduct() {
        System.out.print("Enter product code to delete: ");
        String code = input.nextLine();

        boolean removed = false;
        for (int i = 0; i < productsInventory.size(); i++) {
            if (productsInventory.get(i).getCode().equals(code)) {
                productsInventory.remove(i);
                System.out.println("Product deleted successfully!");
                removed = true;
                break;
            }
        }
        if (!removed) {
            System.out.println("Product not found.");
        }
    }

    public static void printReport() {
        if (productsInventory.isEmpty()) {
            System.out.println("No products available.");
        } else {
            for (Product p : productsInventory) {
                System.out.println(p);
            }
        }
    }
}
