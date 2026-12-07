// Question 19: Accept a character and use if-else to identify whether it's a valid operator (+, -, *, /) and perform the corresponding operation on two input numbers.

import java.util.Scanner;

public class Q19_OperatorValidationCalc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        System.out.print("Enter operator (+, -, *, /): ");
        char op = sc.next().charAt(0);

        if (op == '+') {
            System.out.println("Result: " + (a + b));
        } else if (op == '-') {
            System.out.println("Result: " + (a - b));
        } else if (op == '*') {
            System.out.println("Result: " + (a * b));
        } else if (op == '/') {
            if (b != 0) System.out.println("Result: " + (a / b));
            else System.out.println("Cannot divide by zero.");
        } else {
            System.out.println("Invalid operator!");
        }
        sc.close();
    }
}
