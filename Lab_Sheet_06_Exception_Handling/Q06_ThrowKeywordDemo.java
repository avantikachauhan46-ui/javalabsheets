// Question 6: Accept a student's marks. If < 0 or > 100, explicitly generate an exception using throw.

import java.util.Scanner;

public class Q06_ThrowKeywordDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student marks: ");
        int marks = sc.nextInt();
        try {
            if (marks < 0 || marks > 100) {
                throw new IllegalArgumentException("Marks must be between 0 and 100!");
            }
            System.out.println("Valid marks entered: " + marks);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
