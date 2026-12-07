// Question 22: Write a Java program to reverse the digits of an integer using a while loop.

import java.util.Scanner;

public class Q22_ReverseIntegerWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();
        int rev = 0, temp = num;

        while (temp != 0) {
            rev = rev * 10 + (temp % 10);
            temp /= 10;
        }
        System.out.println("Reversed number: " + rev);
        sc.close();
    }
}
