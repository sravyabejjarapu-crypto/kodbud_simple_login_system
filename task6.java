import java.util.Scanner;

public class LoginSystem {

    // Dummy credentials
    static String storedUsername = "admin";
    static String storedPassword = "1234";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SIMPLE LOGIN SYSTEM =====");

        // User input
        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        // Validate login
        if (username.equals(storedUsername) && password.equals(storedPassword)) {

            System.out.println("\nLogin Successful!");
            System.out.println("Welcome, " + username + " 😊");

        } else {

            System.out.println("\nLogin Failed!");
            System.out.println("Invalid Username or Password.");
        }

        sc.close();
    }
}