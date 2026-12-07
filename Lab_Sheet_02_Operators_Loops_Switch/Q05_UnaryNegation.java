// Question 5: Create a Java program that takes an integer and outputs its negative value using unary operators.

import java.util.Scanner;

public class Q05_UnaryNegation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();
        int neg = -num;
        System.out.println("Negated value: " + neg);
        sc.close();
    }
}
