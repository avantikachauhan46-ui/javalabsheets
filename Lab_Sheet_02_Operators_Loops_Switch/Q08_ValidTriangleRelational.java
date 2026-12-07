// Question 8: Write a Java program to check whether three given angles form a valid triangle.

import java.util.Scanner;

public class Q08_ValidTriangleRelational {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three angles: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();

        boolean isValid = (a > 0) && (b > 0) && (c > 0) && ((a + b + c) == 180);
        System.out.println("Valid Triangle: " + isValid);
        sc.close();
    }
}
