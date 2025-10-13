/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poeapp;
import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author letho07
 */
public class POEApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Login user = null;
        String registrationMessage = "";

        // === REGISTRATION ===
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

            System.out.print("Enter Cell Number (must start with +27 and be 12 characters total): ");
            String cellNumber = scanner.nextLine();

            user = new Login(firstName, lastName, username, password, cellNumber);

            registrationMessage = user.registerUser();
            System.out.println(registrationMessage);

            if (registrationMessage.equals("You have successfully registered!")) {
                break; // Exit loop when registration is successful
            } else {
                System.out.println("Please try registering again.\n");
            }
        }

        // === LOGIN ===
        System.out.println("\n=== Login ===");
        System.out.print("Enter Username: ");
        String enteredUsername = scanner.nextLine();

        System.out.print("Enter Password: ");
        String enteredPassword = scanner.nextLine();

        String status = user.returnLoginStatus(enteredUsername, enteredPassword);
        System.out.println(status);

        // === CONTINUE TO QUICKCHAT ONLY IF LOGIN IS SUCCESSFUL ===
        if (status.startsWith("Welcome")) {
            JOptionPane.showMessageDialog(null, "Welcome to QuickChat!");

            Message messageSystem = new Message(); // Create message object
            int option = 0;

            // === MENU LOOP ===
            while (option != 3) {
                String menu = JOptionPane.showInputDialog(
                    "Please choose an option:\n" +
                    "1) Send Messages\n" +
                    "2) Show Recently Sent Messages\n" +
                    "3) Quit"
                );

                try {
                    option = Integer.parseInt(menu);
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid number (1-3).");
                    continue;
                }

                if (option == 1) {
                    String numStr = JOptionPane.showInputDialog("How many messages would you like to send?");
                    int numMessages = Integer.parseInt(numStr);

                    for (int i = 0; i < numMessages; i++) {
                        JOptionPane.showMessageDialog(null, "Entering details for Message " + (i + 1));

                        String recipient = JOptionPane.showInputDialog("Enter recipient number (must start with +27 and 12 characters): ");
                        String messageText = JOptionPane.showInputDialog("Enter your message (max 250 characters): ");

                        messageSystem.createAndHandleMessage(true, recipient, messageText, i + 1, "1");
                    }

                    JOptionPane.showMessageDialog(null, "Total messages sent: " + messageSystem.returnTotalMessages());
                }

                else if (option == 2) {
                    JOptionPane.showMessageDialog(null, "Coming Soon.");
                }

                else if (option == 3) {
                    JOptionPane.showMessageDialog(null, "Goodbye!");
                }

                else {
                    JOptionPane.showMessageDialog(null, "Invalid option. Please select 1, 2, or 3.");
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "You cannot use QuickChat without logging in.");
        }

        scanner.close();
    }
}
