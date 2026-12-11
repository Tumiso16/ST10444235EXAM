/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.question1;

/**
 *
 * @author Student
 */
import java.util.Scanner;
public class GardenService {
    public static void main(String[] args) {
        
        
        Scanner input = new Scanner(System.in);

        // Customer name
        System.out.print("Enter customer name: ");
        String customerName = input.nextLine();

        // Garden services
        System.out.println("\nGarden Services:");
        System.out.println("1. Leaf Clearance");
        System.out.println("2. Lawn Mowing");
        System.out.println("3. Hedge Cutting");

        System.out.print("Select garden service: ");
        int choice = input.nextInt();

        String service = "";

        if (choice == 1) {
            service = "Leaf Clearance";
        } else if (choice == 2) {
            service = "Lawn Mowing";
        } else if (choice == 3) {
            service = "Hedge Cutting";
        } else {
            System.out.println("Invalid selection!");
            return;
        }

        // Enter price
        System.out.print("Enter price: R");
        double price = input.nextDouble();

        // Calculations
        double vat = price * 0.15;
        double discount = price * 0.05;
        double total = (price - discount) + vat;

        // Display results
        System.out.println("\n----- GARDEN SERVICE RECEIPT -----");
        System.out.println("Customer Name: " + customerName);
        System.out.println("GARDEN SERVICE: " + service);
        System.out.println("VAT: R " + vat);
        System.out.println("DISCOUNT: R " + discount);
        System.out.println("TOTAL: R " + total);

        input.close();
    }
}
    
    

        