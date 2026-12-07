// Question 1: Write a Java program to input and display 5 integers using a 1-D array.

import java.util.Scanner;

public class Q01_InputDisplay1D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        System.out.print("Enter 5 integers: ");
        for (int i = 0; i < 5; i++) arr[i] = sc.nextInt();

        System.out.print("Array elements: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
        sc.close();
    }
}
