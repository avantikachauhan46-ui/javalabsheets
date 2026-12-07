// Question 27: Create a Java program that takes a grade (A-F) and prints its qualitative meaning (e.g., A -> Excellent, B -> Good, etc.) using switch-case.

import java.util.Scanner;

public class Q27_GradeMeaningSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter grade (A-F): ");
        char grade = Character.toUpperCase(sc.next().charAt(0));

        switch (grade) {
            case 'A': System.out.println("Excellent"); break;
            case 'B': System.out.println("Good"); break;
            case 'C': System.out.println("Average"); break;
            case 'D': System.out.println("Below Average"); break;
            case 'F': System.out.println("Fail"); break;
            default: System.out.println("Invalid Grade");
        }
        sc.close();
    }
}
