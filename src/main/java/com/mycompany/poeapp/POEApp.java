/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poeapp;
import java.util.Scanner;

/**
 *
 * @author letho07
 */
public class POEApp {

     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Login user = null;
        String registrationMessage = "";

        // Loop until successful registration
        while (true) {
            System.out.println("=== Registration ===");
            System.out.print("Enter First Name: ");
            String firstName = scanner.nextLine();

            System.out.print("Enter Last Name: ");
            String lastName = scanner.nextLine();

            System.out.print("Enter Username (must include '_' and max 5 chars): ");
            String username = scanner.nextLine();

            System.out.print("Enter Password (min 8 chars, 1 capital, 1 number, 1 special char): ");
            String password = scanner.nextLine();

            System.out.print("Enter Cell Number (must start with +27 and be 12 characters): ");
            String cellNumber = scanner.nextLine();

            // Create Login object
            user = new Login(firstName, lastName, username, password, cellNumber);

            // Try registering
            registrationMessage = user.registerUser();
            System.out.println(registrationMessage);

            if (registrationMessage.equals("You have successfully registered!")) {
                break; // exit loop only if successful
            } else {
                System.out.println("Please try registering again.\n");
            }
        }

        // After successful registration → move to login
        System.out.println("\n=== Login ===");

        System.out.print("Enter Username: ");
        String enteredUsername = scanner.nextLine();

        System.out.print("Enter Password: ");
        String enteredPassword = scanner.nextLine();

        String status = user.returnLoginStatus(enteredUsername, enteredPassword);
        System.out.println(status);

        scanner.close();
    }
}
