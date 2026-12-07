// Question 13: Create a Java program to check if a character is a vowel, consonant, digit, or special symbol using the ternary operator.

import java.util.Scanner;

public class Q13_CharTypeTernary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);
        char lower = Character.toLowerCase(ch);

        String result = (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') ? "Vowel"
                : (lower >= 'a' && lower <= 'z') ? "Consonant"
                : (ch >= '0' && ch <= '9') ? "Digit"
                : "Special Symbol";

        System.out.println(ch + " is a " + result);
        sc.close();
    }
}
