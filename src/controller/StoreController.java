/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.SmartphoneModel;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author mdras
 */
public class StoreController {
    Scanner sc = new Scanner(System.in);
    
    public void addNewProduct(ArrayList<SmartphoneModel> smartphones) {
        System.out.print("Enter Model Code: ");
        String modelCode = sc.nextLine();

        System.out.print("Enter Brand Name: ");
        String brandName = sc.nextLine();

        System.out.print("Enter Model Name: ");
        String modelName = sc.nextLine();

        System.out.print("Enter RAM Size (GB): ");
        int ramSize = sc.nextInt();

        System.out.print("Enter Storage Size (GB): ");
        int memory = sc.nextInt();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();
        sc.nextLine();
        
        SmartphoneModel phone = new SmartphoneModel(modelCode, brandName, modelName, ramSize, memory, price);
        smartphones.add(phone);
        System.out.println("Smartphone added successfully!\n");
    }
        
    public void deleteProduct(ArrayList<SmartphoneModel> smartphones) {
        System.out.print("Enter Model Code to Delete: ");
        String code = sc.nextLine();

        SmartphoneModel toRemove = null;
        for (SmartphoneModel phone : smartphones) {
            if (phone.getModelCode().equalsIgnoreCase(code)) {
                toRemove = phone;
                break;
            }
        }

        if (toRemove != null) {
            smartphones.remove(toRemove);
            System.out.println("Product deleted successfully!\n");
        } else {
            System.out.println("Model Code not found.\n");
        }
    }
    
    public void updateProduct(ArrayList<SmartphoneModel> smartphones) {
        System.out.print("Enter Model Code to Update: ");
        String code = sc.nextLine();

        for (SmartphoneModel phone : smartphones) {
            if (phone.getModelCode().equalsIgnoreCase(code)) {
                System.out.print("Enter New Brand Name: ");
                phone.setBrandName(sc.nextLine());

                System.out.print("Enter New Model Name: ");
                phone.setModelName(sc.nextLine());

                System.out.print("Enter New RAM Size (GB): ");
                phone.setRamSize(sc.nextInt());

                System.out.print("Enter New Storage Size (GB): ");
                phone.setMemory(sc.nextInt());

                System.out.print("Enter New Price: ");
                phone.setPrice(sc.nextDouble());
                sc.nextLine(); // consume newline

                System.out.println("Product updated successfully!\n");
                return;
            }
        }
        System.out.println("Model Code not found.\n");
    }
    
    public void getSmartphoneInfo(ArrayList<SmartphoneModel> smartphones) {
        System.out.print("Enter Model Code to Search: ");
        String code = sc.nextLine();

        for (SmartphoneModel phone : smartphones) {
            if (phone.getModelCode().equalsIgnoreCase(code)) {
                System.out.println("Smartphone Information:\n" + phone);
                return;
            }
        }
        System.out.println("Model Code not found.\n");
    }
        
}
