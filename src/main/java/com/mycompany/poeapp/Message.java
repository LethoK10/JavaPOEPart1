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

    // Variable to track total messages sent
    private int totalMessages = 0;

    // ArrayList to keep messages in memory (for printMessages)
    private ArrayList<String> sentMessages = new ArrayList<>();

    // === Boolean: checkMessageID() ===
    // Ensures that the message ID is not more than 10 characters
    public boolean checkMessageID(String messageID) {
        return messageID.length() <= 10;
    }

    // === Int (but returns boolean): checkRecipientCell() ===
    // Ensures the cell number starts with '+' and is 12 characters long
    public boolean checkRecipientCell(String recipient) {
        return recipient.startsWith("+") && recipient.length() == 12;
    }

    // === String: createMessageHash() ===
    // Creates and returns the message hash using string manipulation
    public String createMessageHash(String messageID, int messageNum, String message) {
        String[] words = message.split(" ");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        String firstTwoDigits = messageID.substring(0, 2);
        return firstTwoDigits + ":" + messageNum + ":" + firstWord.toUpperCase() + lastWord.toUpperCase();
    }

    // === String: SentMessage() ===
    // Allows user to choose if they want to send, store, or disregard the message
    public String SentMessage() {
        String choice = JOptionPane.showInputDialog(
            "Choose an option:\n1) Send Message\n2) Disregard Message\n3) Store Message"
        );

        if (choice == null) return "Cancelled";

        switch (choice) {
            case "1":
                totalMessages++;
                return "Message successfully sent.";
            case "2":
                return "Message disregarded.";
            case "3":
                return "Message successfully stored.";
            default:
                return "Invalid choice.";
        }
    }

    // === String: printMessages() ===
    // Returns all messages sent while the program is running
    public String printMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages sent yet.";
        } else {
            StringBuilder allMessages = new StringBuilder("Messages Sent:\n");
            for (String msg : sentMessages) {
                allMessages.append(msg).append("\n");
            }
            return allMessages.toString();
        }
    }

    // === Int: returnTotalMessagess() ===
    // Returns total number of messages sent
    public int returnTotalMessagess() {
        return totalMessages;
    }

    // === Your own method: storeMessage() ===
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

    // === Main message creation and handling logic ===
    public void createAndHandleMessage(boolean par, String recipient, String messageText, int messageNum, String string1) {
        // Generate a random 10-digit message ID
        String messageID = String.valueOf(1000000000 + new Random().nextInt(900000000));

        // Validate message ID
        if (!checkMessageID(messageID)) {
            JOptionPane.showMessageDialog(null, "Message ID is too long!");
            return;
        }

        // Validate recipient cell number
        if (!checkRecipientCell(recipient)) {
            JOptionPane.showMessageDialog(null,
                "Cell number is incorrectly formatted. It must start with '+' and be 12 characters long.");
            return;
        }

        // Validate message length
        if (messageText.length() > 250) {
            int diff = messageText.length() - 250;
            JOptionPane.showMessageDialog(null,
                "Message exceeds 250 characters by " + diff + ". Please shorten it.");
            return;
        }

        // Create message hash
        String hash = createMessageHash(messageID, messageNum, messageText);

        // Get user choice
        String status = SentMessage();

        // Store message summary for later printing
        if (status.equals("Message successfully sent.")) {
            sentMessages.add("ID: " + messageID + " | To: " + recipient + " | " + messageText);
        }

        // Show message details
        JOptionPane.showMessageDialog(null,
            "Message ID: " + messageID +
            "\nMessage Hash: " + hash +
            "\nRecipient: " + recipient +
            "\nMessage: " + messageText +
            "\nStatus: " + status
        );

        // If user chose to store → save as JSON
        if (status.equals("Message successfully stored.")) {
            storeMessage(messageID, recipient, messageText, hash);
        }
    }

    String returnTotalMessages() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String SentMessage(boolean b, String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}