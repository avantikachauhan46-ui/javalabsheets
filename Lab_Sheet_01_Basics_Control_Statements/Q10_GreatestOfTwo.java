// Question 10: Write a program to find the greatest of two numbers using if-else.

import java.util.Scanner;

public class Q10_GreatestOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a > b) {
            System.out.println(a + " is greater.");
        } else if (b > a) {
            System.out.println(b + " is greater.");
        } else {
            System.out.println("Both numbers are equal.");
        }
        sc.close();
    }
}
