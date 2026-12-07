// Question 5: Accept two numbers and perform division. Use a finally block to display 'Program execution completed.'

import java.util.Scanner;

public class Q05_FinallyBlockDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter two numbers: ");
            int a = sc.nextInt(), b = sc.nextInt();
            System.out.println("Quotient: " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("Exception: Division by zero.");
        } finally {
            System.out.println("Program execution completed.");
        }
        sc.close();
    }
}
