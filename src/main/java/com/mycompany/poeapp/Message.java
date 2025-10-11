/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poeapp;
import javax.swing.JOptionPane;
import java.util.*;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author letho07
 */
public class Message {

    // Keeps track of total messages sent
    private int totalMessages = 0;

    // === Check that Message ID is not more than 10 characters ===
    public boolean checkMessageID(String messageID) {
        return messageID.length() <= 10;
    }

    // === Check that the recipient number starts with + and is 12 characters long (e.g. +27712345678) ===
    public boolean checkRecipientCell(String recipient) {
        return recipient.startsWith("+") && recipient.length() == 12;
    }

    // === Create the Message Hash ===
    // Format example: 12:1:HIMIT
    public String createMessageHash(String messageID, int messageNum, String message) {
        String[] words = message.split(" ");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        String firstTwoDigits = messageID.substring(0, 2);
        return firstTwoDigits + ":" + messageNum + ":" + firstWord.toUpperCase() + lastWord.toUpperCase();
    }

    // === Let the user choose what to do with the message ===
    public String sendMessageOption() {
        String choice = JOptionPane.showInputDialog(
            "Choose an option:\n1) Send Message\n2) Disregard Message\n3) Store Message"
        );

        if (choice == null) return "Cancelled";

        switch (choice) {
            case "1":
                totalMessages++;
                return "Message successfully sent.";
            case "2":
                return "Press 0 to delete message.";
            case "3":
                return "Message successfully stored.";
            default:
                return "Invalid choice.";
        }
    }

    // === Create and handle a new message ===
    public void createAndHandleMessage(String recipient, String messageText, int messageNum) {
        // Generate random 10-digit Message ID
        String messageID = String.valueOf(1000000000 + new Random().nextInt(900000000));

        // Validate Message ID
        if (!checkMessageID(messageID)) {
            JOptionPane.showMessageDialog(null, "Message ID is too long!");
            return;
        }

        // Validate recipient
        if (!checkRecipientCell(recipient)) {
            JOptionPane.showMessageDialog(null,
                "Cell phone number is incorrectly formatted or does not contain an international code. " +
                "Please correct the number and try again.");
            return;
        }

        // Validate message length
        if (messageText.length() > 250) {
            int diff = messageText.length() - 250;
            JOptionPane.showMessageDialog(null,
                "Message exceeds 250 characters by " + diff + ", please reduce size.");
            return;
        }

        // Create the message hash
        String hash = createMessageHash(messageID, messageNum, messageText);

        // Ask the user what to do
        String status = sendMessageOption();

        // Display message details
        JOptionPane.showMessageDialog(null,
            "Message ID: " + messageID +
            "\nMessage Hash: " + hash +
            "\nRecipient: " + recipient +
            "\nMessage: " + messageText +
            "\nStatus: " + status
        );

        // If user chose to store → save it as JSON
        if (status.equals("Message successfully stored.")) {
            storeMessage(messageID, recipient, messageText, hash);
        }
    }

    // === Store Message as JSON file ===
    // JSON storage logic created with assistance from ChatGPT (OpenAI, 2025)
    public void storeMessage(String messageID, String recipient, String message, String hash) {
        try (FileWriter writer = new FileWriter("messages.json", true)) {
            writer.write("{\n");
            writer.write("  \"MessageID\": \"" + messageID + "\",\n");
            writer.write("  \"Recipient\": \"" + recipient + "\",\n");
            writer.write("  \"Message\": \"" + message + "\",\n");
            writer.write("  \"MessageHash\": \"" + hash + "\"\n");
            writer.write("}\n");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving message: " + e.getMessage());
        }
    }

    // === Return total number of messages sent ===
    public int returnTotalMessages() {
        return totalMessages;
    }
}