// Question 1: Write a Java program that accepts two integers from the user and divides the first number by the second number. Handle ArithmeticException when denominator is 0.

import java.util.Scanner;

public class Q01_ArithmeticException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter numerator and denominator: ");
        int a = sc.nextInt(), b = sc.nextInt();
        try {
            System.out.println("Result: " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!");
        }
        sc.close();
    }
}
