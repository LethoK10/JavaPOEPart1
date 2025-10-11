/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poeapp;
import javax.swing.JOptionPane;
import java.util.*;

/**
 *
 * @author letho07
 */
public class Message {
    private int totalMessages = 0; // Count how many messages were sent

    // === Check that the message ID is not more than 10 digits ===
    public boolean checkMessageID(String messageID) {
        return messageID.length() <= 10;
    }

    // === Check that the recipient number starts with +27 and has 12 characters  ===
    public boolean checkRecipientCell(String recipient) {
        return recipient.startsWith("+") && recipient.length() == 12;
    }

    // === Create the message hash ===
    // Example format: 10:1:HIMIT
    public String createMessageHash(String messageID, int messageNum, String message) {
        String[] words = message.split(" ");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        String firstTwoDigits = messageID.substring(0, 2);
        return firstTwoDigits + ":" + messageNum + ":" + firstWord.toUpperCase() + lastWord.toUpperCase();
    }

    // === Choose what to do with the message ===
    public String sendMessageOption() {
        String choice = JOptionPane.showInputDialog(
            "Choose an option:\n1) Send Message\n2) Disregard Message\n3) Store Message for later"
        );

        if (choice == null) return "Cancelled";

        if (choice.equals("1")) {
            totalMessages++;
            return "Message successfully sent.";
        } else if (choice.equals("2")) {
            return "Press 0 to delete message.";
        } else if (choice.equals("3")) {
            return "Message saved for later (stored in memory).";
        } else {
            return "Invalid choice.";
        }
    }

    // === Create and process a message ===
    public void createAndHandleMessage(String recipient, String messageText, int messageNum) {
        // Create a random 10-digit ID
        String messageID = String.valueOf(1000000000 + new Random().nextInt(900000000));

        // Validate message ID
        if (!checkMessageID(messageID)) {
            JOptionPane.showMessageDialog(null, "Message ID is too long!");
            return;
        }

        // Validate recipient
        if (!checkRecipientCell(recipient)) {
            JOptionPane.showMessageDialog(null, "Cell number incorrectly formatted. Must start with + and be 12 digits long.");
            return;
        }

        // Validate message length
        if (messageText.length() > 250) {
            int diff = messageText.length() - 250;
            JOptionPane.showMessageDialog(null, "Message exceeds 250 characters by " + diff + ". Please shorten it.");
            return;
        }

        // Create message hash
        String hash = createMessageHash(messageID, messageNum, messageText);

        // Ask user what to do with message
        String messageStatus = sendMessageOption();

        // Show message summary
        JOptionPane.showMessageDialog(null,
            "Message ID: " + messageID +
            "\nMessage Hash: " + hash +
            "\nRecipient: " + recipient +
            "\nMessage: " + messageText +
            "\nStatus: " + messageStatus
        );

        // If user chose to "store" message, just display a simple note
        if (messageStatus.equals("Message saved for later (stored in memory).")) {
            System.out.println("Stored Message -> " + messageText);
        }
    }

    // === Return the total number of messages sent ===
    public int returnTotalMessages() {
        return totalMessages;
    }
    
}
