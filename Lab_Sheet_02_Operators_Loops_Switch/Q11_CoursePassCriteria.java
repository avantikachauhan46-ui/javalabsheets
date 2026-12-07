// Question 11: Create a Java program to check if a student passes a course, where they must have at least 40% in theory AND 50% in practical OR overall, 50%.

import java.util.Scanner;

public class Q11_CoursePassCriteria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Theory %, Practical %, Overall %: ");
        double theory = sc.nextDouble();
        double practical = sc.nextDouble();
        double overall = sc.nextDouble();

        if ((theory >= 40 && practical >= 50) || overall >= 50) {
            System.out.println("Student PASSED the course.");
        } else {
            System.out.println("Student FAILED the course.");
        }
        sc.close();
    }
}
