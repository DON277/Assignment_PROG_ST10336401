/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registration;

import java.util.Scanner;

public class Registration {
    private String username;
    private String name;
    private String surname;
    private String password;
    private String cellphoneNum;

    public void collectInfo() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your Name: ");
        name = input.nextLine();

        System.out.print("Enter your Surname: ");
        surname = input.nextLine();

        // Username validation
        do {
            System.out.print("Enter a Username (must contain '_' and ≤ 5 characters): ");
            username = input.nextLine();
            if (!Login.checkUserName(username)) {
                System.out.println("❌ Username incorrectly formatted!");
            }
        } while (!Login.checkUserName(username));

        // Password validation
        do {
            System.out.print("Enter a Password (8+ chars, with capital, number, special char): ");
            password = input.nextLine();
            if (!Login.checkPasswordComplexity(password)) {
                System.out.println("❌ Password incorrectly formatted!");
            }
        } while (!Login.checkPasswordComplexity(password));

        // Cell number validation
        do {
            System.out.print("Enter your phone number (+27xxxxxxxxx): ");
            cellphoneNum = input.nextLine();
            if (!Login.checkCellPhoneNumber(cellphoneNum)) {
                System.out.println("❌ Invalid cellphone number format!");
            }
        } while (!Login.checkCellPhoneNumber(cellphoneNum));

        // Display registration message
        String regMsg = Login.registerUser(name, surname, username, password, cellphoneNum);
        System.out.println("\n✅ " + regMsg);

        // Proceed to login
        Login login = new Login(username, password, name, surname);
        login.loginPrompt();
    }

    public static void main(String[] args) {
        Registration reg = new Registration();
        reg.collectInfo();
    }
}
    
    
    
    
    
