// Question 5: Accept a floating-point number and convert it explicitly to an integer. Print both the original and the converted values.

import java.util.Scanner;

public class Q05_ExplicitTypeCasting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a floating-point number: ");
        double original = sc.nextDouble();
        int converted = (int) original;

        System.out.println("Original double value: " + original);
        System.out.println("Converted int value: " + converted);
        sc.close();
    }
}
