package com.example.jdbc;
import java.util.*;

public class ProductApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();
        int choice;

        do {
            System.out.println("\n=== PRODUCT MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ProductID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    dao.addProduct(new Product(id, name, price, qty));
                    break;

                case 2:
                    dao.viewProducts();
                    break;

                case 3:
                    System.out.print("Enter ProductID to update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new name: ");
                    String uname = sc.nextLine();
                    System.out.print("Enter new price: ");
                    double uprice = sc.nextDouble();
                    System.out.print("Enter new quantity: ");
                    int uqty = sc.nextInt();
                    dao.updateProduct(new Product(uid, uname, uprice, uqty));
                    break;

                case 4:
                    System.out.print("Enter ProductID to delete: ");
                    int did = sc.nextInt();
                    dao.deleteProduct(did);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);
        sc.close();
    }
}
