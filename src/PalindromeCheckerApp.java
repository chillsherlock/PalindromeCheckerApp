import java.util.Scanner;

public class PalindromeCheckerApp {

    public static void main(String[] args) {

        // =============================
        // UC1: Application Entry
        // =============================
        System.out.println("===================================");
        System.out.println("     Palindrome Checker App");
        System.out.println("     Version: 1.0.0");
        System.out.println("===================================");
        System.out.println("Welcome to the Palindrome Checker Application!\n");

        // =============================
        // UC2: Take Input From User
        // =============================
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a word to check: ");
        String word = scanner.nextLine();

        // For now, just display what user entered
        System.out.println("You entered: " + word);

        System.out.println("\nProgram Ended Successfully.");

        scanner.close();
    }
}