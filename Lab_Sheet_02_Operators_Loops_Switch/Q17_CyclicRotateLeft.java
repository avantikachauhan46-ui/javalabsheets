// Question 17: Create a Java program to cyclically rotate the bits of an integer to the left by 2 positions.

import java.util.Scanner;

public class Q17_CyclicRotateLeft {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = sc.nextInt();
        int rotated = (n << 2) | (n >>> (32 - 2));

        System.out.println("Original: " + n + " (" + Integer.toBinaryString(n) + ")");
        System.out.println("Rotated Left by 2: " + rotated + " (" + Integer.toBinaryString(rotated) + ")");
        sc.close();
    }
}
