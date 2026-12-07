// Question 2: Create an integer array containing 5 elements. Ask the user to enter an array index and handle invalid index.

import java.util.Scanner;

public class Q02_ArrayIndexOutOfBounds {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter index (0-4): ");
        int idx = sc.nextInt();
        try {
            System.out.println("Element: " + arr[idx]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index! Valid range is 0 to 4.");
        }
        sc.close();
    }
}
