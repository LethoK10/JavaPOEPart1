/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poeapp;
import java.util.regex.*;

/**
 *
 * @author letho07
 */
public class Login {
    
   // User details
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellNumber;
    private boolean isRegistered = false; // Track registration status

    // Constructor
    public Login(String firstName, String lastName, String username, String password, String cellNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellNumber = cellNumber;
    }

    // Username validation: must contain underscore and max 5 characters
    public boolean checkUserName() {
        return username.matches("^(?=.*_).{1,5}$");
    }

    // Password validation: at least 8 chars, one capital, one number, one special character
    public boolean checkPasswordComplexity() {
        return password.matches("^(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z0-9]).{8,}$");
    }

    // Cell number validation: must start with +27 and be exactly 12 characters
    public boolean checkCellPhoneNumber() {
        return cellNumber.matches("^\\+27\\d{9}$"); 
    }

    // Register user
    public String registerUser() {
        if (!checkUserName()) {
            isRegistered = false;
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity()) {
            isRegistered = false;
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber()) {
            isRegistered = false;
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
        isRegistered = true;
        return "You have successfully registered!";
    }

    // Login (only allowed if registered first)
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        if (!isRegistered) {
            System.out.println("Please register successfully before logging in.");
            return false;
        }
        return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);
    }

    // Login status message
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (!isRegistered) {
            return "You must successfully register before you can log in.";
        }
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + this.firstName + " " + this.lastName + ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    
    }
}
