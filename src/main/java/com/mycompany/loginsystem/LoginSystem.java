/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.loginsystem;

/**
 *
 * @author Engineer
 */
import java.io.Console;

public class LoginSystem {
    public static void main(String[] args) {
        // Hardcoded username and password for demonstration
        final String USERNAME = "admin";
        final String PASSWORD = "password123";

        Console console = System.console(); // To read password securely

        if (console == null) {
            System.out.println("No console available. Run this program in terminal/command prompt.");
            return;
        }

        int attempts = 0; // Counter for number of attempts

        while (attempts < 3) {
            // Prompt user for username
            String enteredUsername = console.readLine("Enter username: ");

            // Prompt user for password, masking input
            char[] enteredPasswordArray = console.readPassword("Enter password: ");
            String enteredPassword = new String(enteredPasswordArray);

            // Check if username and password match
            if (enteredUsername.equals(USERNAME) && enteredPassword.equals(PASSWORD)) {
                System.out.println("Login successful! Welcome, " + USERNAME + ".");
                break; // Exit loop if login is successful
            } else {
                attempts++;
                System.out.println("Incorrect username or password. Try again.");
                System.out.println("Attempts left: " + (3 - attempts));
            }

            // If all 3 attempts are used
            if (attempts == 3) {
                System.out.println("Maximum login attempts reached. Access denied.");
            }
        }
    }
}
