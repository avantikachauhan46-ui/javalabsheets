// Question 18: Write a Java program to search for an element in a 3-D array and display its position.

import java.util.Scanner;

public class Q18_Search3DArray {
    public static void main(String[] args) {
        int[][][] arr = {{{10, 20}, {30, 40}}, {{50, 60}, {70, 80}}};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                for (int k = 0; k < arr[i][j].length; k++) {
                    if (arr[i][j][k] == key) {
                        System.out.println("Found at index [" + i + "][" + j + "][" + k + "]");
                        found = true;
                    }
                }
            }
        }
        if (!found) System.out.println("Element not found.");
        sc.close();
    }
}
