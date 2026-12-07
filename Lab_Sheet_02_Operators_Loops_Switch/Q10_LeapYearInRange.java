// Question 10: Write a Java program to determine if a given year is both a leap year and within a given range.

import java.util.Scanner;

public class Q10_LeapYearInRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter year, start range, end range: ");
        int year = sc.nextInt();
        int start = sc.nextInt();
        int end = sc.nextInt();

        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        boolean inRange = (year >= start && year <= end);

        if (isLeap && inRange) {
            System.out.println(year + " is a leap year AND within [" + start + ", " + end + "].");
        } else {
            System.out.println("Condition not satisfied.");
        }
        sc.close();
    }
}
