// Question 26: Input a five-digit number and check whether the first and last digits are the same using arithmetic expressions.

import java.util.Scanner;

public class Q26_FiveDigitFirstLastSame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a 5-digit number: ");
        int num = sc.nextInt();

        int firstDigit = num / 10000;
        int lastDigit = num % 10;

        if (firstDigit == lastDigit) {
            System.out.println("First and last digits are the SAME (" + firstDigit + ").");
        } else {
            System.out.println("First (" + firstDigit + ") and last (" + lastDigit + ") digits are DIFFERENT.");
        }
        sc.close();
    }
}
