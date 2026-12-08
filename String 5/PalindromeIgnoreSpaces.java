public class PalindromeIgnoreSpaces {
    public static void main(String[] args) {
        String str = "Never odd or even";

        String cleaned = str.toLowerCase().replace(" ", "");

        String reversed = "";

        for (int i = cleaned.length() - 1; i >= 0; i--) {
            reversed += cleaned.charAt(i);
        }

        if (cleaned.equals(reversed)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a palindrome");
        }
    }
}