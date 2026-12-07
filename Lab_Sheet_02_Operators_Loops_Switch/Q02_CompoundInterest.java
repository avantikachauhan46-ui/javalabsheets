// Question 2: Create a Java program to calculate the compound interest given principal, rate, and time.

import java.util.Scanner;

public class Q02_CompoundInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Principal, Rate (%), and Time (years): ");
        double p = sc.nextDouble();
        double r = sc.nextDouble();
        double t = sc.nextDouble();

        double amount = p * Math.pow((1 + r / 100.0), t);
        double ci = amount - p;
        System.out.printf("Compound Interest: %.2f%n", ci);
        System.out.printf("Total Amount: %.2f%n", amount);
        sc.close();
    }
}
