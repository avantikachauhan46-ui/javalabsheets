// Question 15: Create a Java program to count the number of set bits (1s) in the binary representation of a number using bitwise operators.

import java.util.Scanner;

public class Q15_CountSetBits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = sc.nextInt();
        int count = 0, temp = n;

        while (temp != 0) {
            count += (temp & 1);
            temp >>>= 1;
        }
        System.out.println("Binary: " + Integer.toBinaryString(n) + " -> Set bits: " + count);
        sc.close();
    }
}
