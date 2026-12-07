// Question 7: Write a Java program to input and display elements of a 3x3 matrix.

import java.util.Scanner;

public class Q07_Matrix3x3InputDisplay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] mat = new int[3][3];
        System.out.println("Enter 9 elements for 3x3 matrix:");
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                mat[i][j] = sc.nextInt();

        System.out.println("Matrix:");
        for (int[] row : mat) {
            for (int val : row) System.out.print(val + "	");
            System.out.println();
        }
        sc.close();
    }
}
