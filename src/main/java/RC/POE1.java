/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package RC;
import java.util.Scanner;

/**
 *
 * @author RC_Student_Lab
 */
public class POE1 {

    public static void main(String[] args) {
        Login login = new Login();
           Scanner scanner = new Scanner(System.in);
           
           //Registration
           System.out.println("\n--- Registration ---");
           System.out.print("Enter First name: ");
           String firstName = scanner.nextLine();
           System.out.print("Enter Last name: ");
           String lastName = scanner.nextLine();
           System.out.print("Enter username: ");
           String username = scanner.nextLine();
           System.out.print("Enter your password: ");
           String password = scanner.nextLine();
           System.out.print("Enter your South African phone number: ");
           String phoneNumber = scanner.nextLine();
           
           String regMessage = login.userRegistration(firstName, lastName, username, password, phoneNumber);
           System.out.println(regMessage);
           
           //Login
           System.out.println("\n--- Login ---");
           System.out.print("Enter your username: ");
           String loginUsername = scanner.nextLine();
           System.out.print("Enter your password: ");
           String loginPass = scanner.nextLine();
           
           boolean success = login.userLogin(username, password);
           System.out.println(login.returnLoginStatus(success));
    }
}
