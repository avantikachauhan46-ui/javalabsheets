// Question 2: Create a Java program to input 10 integers and display them in reverse order.

import java.util.Scanner;

public class Q02_Reverse1DArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        System.out.print("Enter 10 integers: ");
        for (int i = 0; i < 10; i++) arr[i] = sc.nextInt();

        System.out.print("Reverse order: ");
        for (int i = 9; i >= 0; i--) System.out.print(arr[i] + " ");
        System.out.println();
        sc.close();
    }
}
