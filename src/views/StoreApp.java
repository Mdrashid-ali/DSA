/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package views;
import controller.StoreController;
import model.SmartphoneModel;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author mdras
 */
public class StoreApp {
    
    static ArrayList<SmartphoneModel> smartphones = new ArrayList<>();

    public static void main(String[] args) {
        StoreController controller = new StoreController();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Smartphone Inventory Management ===");
            System.out.println("1. Add New Product");
            System.out.println("2. Delete Product");
            System.out.println("3. Update Product");
            System.out.println("4. Get Smartphone Info");
            System.out.println("5. View All Products");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> controller.addNewProduct(smartphones);
                case 2 -> controller.deleteProduct(smartphones);
                case 3 -> controller.updateProduct(smartphones);
                case 4 -> controller.getSmartphoneInfo(smartphones);
                case 5 -> {
                    if (smartphones.isEmpty()) {
                        System.out.println("No products available.\n");
                    } else {
                        System.out.println("\n All Products:");
                        for (SmartphoneModel phone : smartphones) {
                            System.out.println(phone);
                        }
                    }
                }
                case 0 -> System.out.println("Exiting... Goodbye!");
                default -> System.out.println("Invalid choice, try again.");
            }
        } while (choice != 0);

        sc.close();
    }
    
}
