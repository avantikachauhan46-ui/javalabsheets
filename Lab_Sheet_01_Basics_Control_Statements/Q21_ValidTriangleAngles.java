// Question 21: Accept three angles and check whether they can form a valid triangle (sum of angles = 180).

import java.util.Scanner;

public class Q21_ValidTriangleAngles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three angles: ");
        int a1 = sc.nextInt();
        int a2 = sc.nextInt();
        int a3 = sc.nextInt();

        if (a1 > 0 && a2 > 0 && a3 > 0 && (a1 + a2 + a3 == 180)) {
            System.out.println("Valid Triangle.");
        } else {
            System.out.println("Invalid Triangle.");
        }
        sc.close();
    }
}
