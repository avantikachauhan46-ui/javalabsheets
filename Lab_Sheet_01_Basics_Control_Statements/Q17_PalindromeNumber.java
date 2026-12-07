// Question 17: Accept an integer and check whether it is a palindrome using arithmetic operations and type casting.

import java.util.Scanner;

public class Q17_PalindromeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a 3-digit integer: ");
        int num = sc.nextInt();

        int first = num / 100;
        int last = num % 10;

        if (first == last) {
            System.out.println(num + " is a Palindrome.");
        } else {
            System.out.println(num + " is NOT a Palindrome.");
        }
        sc.close();
    }
}
