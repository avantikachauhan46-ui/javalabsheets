// Question 25: Accept two integers and a logical operator as a character. Use if-else to perform the logical operation and display the result.

import java.util.Scanner;

public class Q25_LogicalOperatorDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two integers (0 for false, non-zero for true): ");
        boolean b1 = sc.nextInt() != 0;
        boolean b2 = sc.nextInt() != 0;
        System.out.print("Enter logical operator (& for AND, | for OR, ^ for XOR): ");
        char op = sc.next().charAt(0);

        if (op == '&') {
            System.out.println("Result (AND): " + (b1 && b2));
        } else if (op == '|') {
            System.out.println("Result (OR): " + (b1 || b2));
        } else if (op == '^') {
            System.out.println("Result (XOR): " + (b1 ^ b2));
        } else {
            System.out.println("Invalid operator.");
        }
        sc.close();
    }
}
