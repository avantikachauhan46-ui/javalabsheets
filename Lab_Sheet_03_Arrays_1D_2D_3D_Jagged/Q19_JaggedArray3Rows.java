// Question 19: Write a Java program to create and display a jagged array with 3 rows of different lengths.

public class Q19_JaggedArray3Rows {
    public static void main(String[] args) {
        int[][] jagged = {
            {1, 2},
            {3, 4, 5, 6},
            {7, 8, 9}
        };

        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                System.out.print(jagged[i][j] + " ");
            }
            System.out.println();
        }
    }
}
