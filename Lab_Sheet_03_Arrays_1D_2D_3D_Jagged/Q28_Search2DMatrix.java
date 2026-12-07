// Question 28: Search for an element in a 2-D array and display its row & column position.

import java.util.Scanner;

public class Q28_Search2DMatrix {
    public static void main(String[] args) {
        int[][] mat = {{11, 22, 33}, {44, 55, 66}, {77, 88, 99}};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] == key) {
                    System.out.println("Found at Row " + i + ", Column " + j);
                    found = true;
                }
            }
        }
        if (!found) System.out.println("Element not found.");
        sc.close();
    }
}
