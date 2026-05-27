package Ss16Rikke.Kha1.prsentation;

import Ss15Rikke.LT3.model.Product;

import java.util.HashMap;
import java.util.Scanner;

public class ProductManagementSystem {
    private static HashMap<Integer, Product> productMap = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Product Management System ---");
            System.out.println("1. Add Product");
            System.out.println("2. Edit Product");
            System.out.println("3. Delete Product");
            System.out.println("4. Display Products");
            System.out.println("5. Filter Products (Price > 100)");
            System.out.println("6. Total Value of Products");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: {
                    System.out.print("Enter Product ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    if (productMap.containsKey(id)) {
                        System.out.println("Product ID already exists!");
                    } else {
                        System.out.print("Enter Product Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter Product Price: ");
                        double price = scanner.nextDouble();

                        Product newProduct = new Product(id, name, price);
                        productMap.put(id, newProduct);
                        System.out.println("Product added successfully.");
                    }
                    break;
                }
                case 2: {
                    System.out.print("Enter Product ID to edit: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    if (productMap.containsKey(id)) {
                        System.out.print("Enter new Product Name: ");
                        String newName = scanner.nextLine();

                        System.out.print("Enter new Product Price: ");
                        double newPrice = scanner.nextDouble();

                        Product product = productMap.get(id);
                        product.setName(newName);
                        product.setPrice(newPrice);

                        System.out.println("Product updated successfully.");
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;
                }
                case 3: {
                    System.out.print("Enter Product ID to delete: ");
                    int id = scanner.nextInt();

                    if (productMap.containsKey(id)) {
                        productMap.remove(id);
                        System.out.println("Product deleted successfully.");
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;
                }
                case 4: {
                    if (productMap.isEmpty()) {
                        System.out.println("No products available.");
                    } else {
                        for (Product product : productMap.values()) {
                            System.out.println(product.toString());
                        }
                    }
                    break;
                }
                case 5: {
                    System.out.println("Products with price greater than 100:");
                    productMap.values().stream()
                            .filter(product -> product.getPrice() > 100)
                            .forEach(product -> System.out.println(product.toString()));
                    break;
                }
                case 6: {
                    double total = productMap.values().stream()
                            .mapToDouble(Product::getPrice)
                            .sum();
                    System.out.println("Total value of products: " + total);
                    break;
                }
                case 0: {
                    System.out.println("Exiting program...");
                    scanner.close();
                    System.exit(0);
                    break;
                }
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
