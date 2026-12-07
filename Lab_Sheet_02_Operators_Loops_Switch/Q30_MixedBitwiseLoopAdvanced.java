// Question 30: Write a Java program that uses shift operators to check if a number is a power of 4, uses bitwise to toggle the 3rd bit, uses a for loop to print its multiplication table skipping multiples of 6 using continue, and stops if it reaches a multiple of 48 using break.

import java.util.Scanner;

public class Q30_MixedBitwiseLoopAdvanced {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int n = sc.nextInt();

        // Check power of 4 using shift/bitwise
        boolean isPowerOf4 = (n > 0) && ((n & (n - 1)) == 0) && ((n & 0x55555555) != 0);
        System.out.println(n + " is power of 4: " + isPowerOf4);

        // Toggle 3rd bit (index 2 -> 1 << 2 = 4)
        int toggled = n ^ (1 << 2);
        System.out.println("After toggling 3rd bit: " + toggled);

        System.out.println("Multiplication table of " + toggled + " (skipping multiples of 6, stopping at multiple of 48):");
        for (int i = 1; i <= 15; i++) {
            int prod = toggled * i;
            if (prod % 48 == 0) {
                System.out.println("Reached multiple of 48 (" + prod + "). Stopping.");
                break;
            }
            if (prod % 6 == 0) {
                continue;
            }
            System.out.print(prod + " ");
        }
        System.out.println();
        sc.close();
    }
}
