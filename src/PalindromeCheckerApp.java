import java.util.Scanner;

public class PalindromeCheckerApp {

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("       Palindrome Checker App");
        System.out.println("       Version: 1.0.0");
        System.out.println("===================================");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a sentence to check: ");
        String input = scanner.nextLine();

        // Normalize string
        String normalized = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        boolean isPalindrome = checkPalindrome(normalized, 0, normalized.length() - 1);

        if (isPalindrome)
            System.out.println("\"" + input + "\" is a Palindrome (ignoring case and spaces).");
        else
            System.out.println("\"" + input + "\" is NOT a Palindrome.");

        scanner.close();
    }

    private static boolean checkPalindrome(String str, int start, int end) {

        if (start >= end)
            return true;

        if (str.charAt(start) != str.charAt(end))
            return false;

        return checkPalindrome(str, start + 1, end - 1);
    }
}