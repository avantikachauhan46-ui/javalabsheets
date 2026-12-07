// Question 22: Input the length and breadth of a rectangle, and determine whether it is a square using if-else.

import java.util.Scanner;

public class Q22_RectangleOrSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length and breadth: ");
        double l = sc.nextDouble();
        double b = sc.nextDouble();

        if (l == b) {
            System.out.println("It is a Square.");
        } else {
            System.out.println("It is a Rectangle (not a square).");
        }
        sc.close();
    }
}
