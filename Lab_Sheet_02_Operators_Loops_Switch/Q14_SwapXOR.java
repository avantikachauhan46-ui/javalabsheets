// Question 14: Write a Java program to swap two integers without using a temporary variable (use XOR).

import java.util.Scanner;

public class Q14_SwapXOR {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a and b: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After XOR swap: a = " + a + ", b = " + b);
        sc.close();
    }
}
