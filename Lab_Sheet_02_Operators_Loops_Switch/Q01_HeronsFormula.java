// Question 1: Write a Java program to find the area of a triangle given its three sides using Heron's formula.

import java.util.Scanner;

public class Q01_HeronsFormula {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three sides of triangle: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double s = (a + b + c) / 2.0;
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        System.out.printf("Area of Triangle: %.2f%n", area);
        sc.close();
    }
}
