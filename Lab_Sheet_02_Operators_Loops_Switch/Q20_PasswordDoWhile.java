// Question 20: Write a Java program to repeatedly accept a password until the correct one is entered (use do-while).

import java.util.Scanner;

public class Q20_PasswordDoWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String correct = "java2026";
        String input;

        do {
            System.out.print("Enter password: ");
            input = sc.next();
            if (!input.equals(correct)) {
                System.out.println("Incorrect password. Try again.");
            }
        } while (!input.equals(correct));

        System.out.println("Access Granted!");
        sc.close();
    }
}
