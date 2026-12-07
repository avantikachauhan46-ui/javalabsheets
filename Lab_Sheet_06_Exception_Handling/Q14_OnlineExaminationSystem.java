// Question 14: Online examination system validating marks (0-100) with InvalidExamMarksException, displaying PASS (>=40) or FAIL (<40), and finally.

import java.util.Scanner;

class InvalidExamMarksException extends Exception {
    public InvalidExamMarksException(String msg) { super(msg); }
}

public class Q14_OnlineExaminationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter exam marks: ");
            double marks = Double.parseDouble(sc.next());

            if (marks < 0 || marks > 100) {
                throw new InvalidExamMarksException("Marks must be between 0 and 100.");
            }
            if (marks >= 40) System.out.println("Result: PASS");
            else System.out.println("Result: FAIL");
        } catch (InvalidExamMarksException e) {
            System.out.println("Exam Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Enter numeric marks.");
        } finally {
            System.out.println("Exam result processing completed.");
        }
        sc.close();
    }
}
