// Question 12: Write a Java program to find the smallest of four numbers using nested ternary operators.

import java.util.Scanner;

public class Q12_SmallestOfFourTernary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter four integers: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt(), d = sc.nextInt();

        int min = (a < b ? a : b) < (c < d ? c : d) ? (a < b ? a : b) : (c < d ? c : d);
        System.out.println("Smallest number: " + min);
        sc.close();
    }
}
