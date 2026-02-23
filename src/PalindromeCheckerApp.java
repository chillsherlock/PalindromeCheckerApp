import java.util.Scanner;

public class PalindromeCheckerApp {

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("       Palindrome Checker App");
        System.out.println("       Version: 1.0.0");
        System.out.println("===================================");
        System.out.println("Welcome to the Palindrome Checker Application!\n");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a word to check: ");
        String input = scanner.nextLine();

        System.out.println("You entered: " + input);

        scanner.close();
    }
}