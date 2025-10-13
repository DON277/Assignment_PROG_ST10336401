/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

  package registration;

import java.util.Scanner;

public class Login {
    private String storedUsername;
    private String storedPassword;
    private String firstName;
    private String lastName;

    public Login(String username, String password, String firstName, String lastName) {
        this.storedUsername = username;
        this.storedPassword = password;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Username validation
    public static boolean checkUserName(String RegUsername) {
        return RegUsername.contains("_") && RegUsername.length() <= 5;
    }

    // Password validation
    public static boolean checkPasswordComplexity(String RegPassword) {
        boolean hasMinLength = RegPassword.length() >= 8;
        boolean hasUppercase = RegPassword.matches(".[A-Z].");
        boolean hasDigit = RegPassword.matches(".\\d.");
        boolean hasSpecialChar = RegPassword.matches(".[^a-zA-Z0-9].");
        return hasMinLength && hasUppercase && hasDigit && hasSpecialChar;
    }

    // Cell number validation
    public static boolean checkCellPhoneNumber(String cellphoneNum) {
        return cellphoneNum.matches("\\+27\\d{9}");
    }

    // Register message
    public static String registerUser(String firstName, String lastName, String username, String password, String cell) {
        if (!checkUserName(username)) {
            return "Username is not correctly formatted. Please ensure your username contains an underscore and ≤ 5 characters.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted. It must contain 8+ chars, a capital letter, number, and special character.";
        }
        if (!checkCellPhoneNumber(cell)) {
            return "Cell number is incorrectly formatted. Ensure it starts with +27 and has 12 digits.";
        }
        return "Welcome " + firstName + " " + lastName + "! Registration successful.";
    }

    // Login process (console-based)
    public void loginPrompt() {
        Scanner input = new Scanner(System.in);
        System.out.println("\n=== LOGIN ===");

        System.out.print("Enter Username: ");
        String enteredUsername = input.nextLine();

        System.out.print("Enter Password: ");
        String enteredPassword = input.nextLine();

        boolean success = loginUser(enteredUsername, enteredPassword);
        System.out.println(returnLoginStatus(success));

        if (success) {
            System.out.println("\n✅ Login successful! Launching QuickChat...");
            Message.startMessaging(); // triggers JOptionPane-based message system
        } else {
            System.out.println("\n❌ Incorrect login details. Try again later.");
        }
    }

    // Check login credentials
    public boolean loginUser(String username, String password) {
        return username.equals(storedUsername) && password.equals(storedPassword);
    }

    // Login status message
    public String returnLoginStatus(boolean success) {
        return success ? "Login successful" : "Login failed";
    }

   
}  
    
    
    
    
    
    
    
    
    
    
