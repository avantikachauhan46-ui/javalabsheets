// Question 6: Write a Java program to gradually reduce a number by half using /= until it becomes less than 1, counting the number of steps.

import java.util.Scanner;

public class Q06_HalveUntilLessThanOne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        double num = sc.nextDouble();
        int steps = 0;

        while (num >= 1.0) {
            num /= 2.0;
            steps++;
            System.out.println("Step " + steps + ": " + num);
        }
        System.out.println("Total steps taken: " + steps);
        sc.close();
    }
}
