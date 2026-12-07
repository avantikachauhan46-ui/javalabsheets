// Question 16: Write a Java program to perform fast multiplication and division of a number by powers of two using shift operators.

import java.util.Scanner;

public class Q16_ShiftMultiplyDivide {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number and power k: ");
        int num = sc.nextInt();
        int k = sc.nextInt();

        System.out.println(num + " * 2^" + k + " = " + (num << k));
        System.out.println(num + " / 2^" + k + " = " + (num >> k));
        sc.close();
    }
}
