// Question 21: Create a Java program to display all factors of a number using a do-while loop.

import java.util.Scanner;

public class Q21_FactorsDoWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int num = sc.nextInt();
        int i = 1;

        System.out.print("Factors of " + num + ": ");
        do {
            if (num % i == 0) {
                System.out.print(i + " ");
            }
            i++;
        } while (i <= num);
        System.out.println();
        sc.close();
    }
}
