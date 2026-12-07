// Question 10: Create a custom exception InvalidMarksException and throw it if marks are outside 0-100.

import java.util.Scanner;

class InvalidMarksException extends Exception {
    public InvalidMarksException(String msg) { super(msg); }
}

public class Q10_CustomInvalidMarksException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks (0-100): ");
        int marks = sc.nextInt();
        try {
            if (marks < 0 || marks > 100) {
                throw new InvalidMarksException("InvalidMarksException: Marks " + marks + " out of range (0-100).");
            }
            System.out.println("Marks recorded: " + marks);
        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
