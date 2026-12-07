// Question 14: Write a Java program to input and display elements of a 2x2x2 3-D array.

import java.util.Scanner;

public class Q14_Array3DInputDisplay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][][] arr = new int[2][2][2];
        System.out.println("Enter 8 elements for 2x2x2 3D array:");
        for (int i = 0; i < 2; i++)
            for (int j = 0; j < 2; j++)
                for (int k = 0; k < 2; k++)
                    arr[i][j][k] = sc.nextInt();

        for (int i = 0; i < 2; i++) {
            System.out.println("Layer " + i + ":");
            for (int j = 0; j < 2; j++) {
                for (int k = 0; k < 2; k++) System.out.print(arr[i][j][k] + " ");
                System.out.println();
            }
        }
        sc.close();
    }
}
