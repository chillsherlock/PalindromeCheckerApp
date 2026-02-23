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

        // =============================
        // UC3: Reverse Logic Using Loop
        // =============================
        String reversed = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }

        System.out.println("\nReversed word: " + reversed);

        // Compare original and reversed
        if (word.equals(reversed)) {
            System.out.println(word + " is a Palindrome.");
        } else {
            System.out.println(word + " is NOT a Palindrome.");
        }

        System.out.println("\nProgram Ended Successfully.");

        scanner.close();
    }
}