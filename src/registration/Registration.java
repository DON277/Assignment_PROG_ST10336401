/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registration;

import java.util.Scanner;

// ---------------- Registration Class ----------------
public class Registration {
    Scanner input = new Scanner(System.in);
    String Username;
    String Name;
    String Surname;
    String Password;
    String cellphoneNum;

    public void collectInfo() {
        // prompt user for name
        System.out.println("Please enter your name:");
        Name = input.nextLine();

        // prompt user for surname
        System.out.println("Please enter your surname:");
        Surname = input.nextLine();

        // prompt user for username
        do {
            System.out.println("Please enter your username:");
            Username = input.nextLine();
        } while (!Login.checkUserName(Username));

        // prompt user for password
        do {
            System.out.println("Please enter a password:");
            Password = input.nextLine();
        } while (!Login.checkPasswordComplexity(Password));

        // prompt user for cellphone number
        do {
            System.out.println("Please enter your phone number (format: +27xxxxxxxxx):");
            cellphoneNum = input.nextLine();
        } while (!Login.checkCellPhoneNumber(cellphoneNum));

        // Register the user
        String registerMessage = Login.registerUser(Name, Surname, Username, Password, cellphoneNum);
        System.out.println(registerMessage);

        // Example login
        Login login = new Login(Username, Password, Name, Surname);
        boolean loginStatus = login.loginUser(Username, Password);
        System.out.println(login.returnLoginStatus(loginStatus));
    }

    public static void main(String[] args) {
        Registration reg = new Registration();
        reg.collectInfo();
    }
}


    
    
    
    
    
