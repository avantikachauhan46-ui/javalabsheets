// Question 9: Write a Java program to find the sum of each row in a matrix.

public class Q09_MatrixRowSum {
    public static void main(String[] args) {
        int[][] mat = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        for (int i = 0; i < mat.length; i++) {
            int rowSum = 0;
            for (int j = 0; j < mat[i].length; j++) rowSum += mat[i][j];
            System.out.println("Sum of Row " + (i + 1) + ": " + rowSum);
        }
    }
}
