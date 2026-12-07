// Question 28: Accept a number and display the number of digits using expressions and if-else.

import java.util.Scanner;

public class Q28_CountDigitsIfElse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer (up to 5 digits): ");
        int num = Math.abs(sc.nextInt());

        if (num < 10) {
            System.out.println("1 digit");
        } else if (num < 100) {
            System.out.println("2 digits");
        } else if (num < 1000) {
            System.out.println("3 digits");
        } else if (num < 10000) {
            System.out.println("4 digits");
        } else if (num < 100000) {
            System.out.println("5 digits");
        } else {
            System.out.println("More than 5 digits");
        }
        sc.close();
    }
}
