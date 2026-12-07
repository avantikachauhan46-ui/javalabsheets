// Question 10: Create a Java program to find the sum of each column in a matrix.

public class Q10_MatrixColSum {
    public static void main(String[] args) {
        int[][] mat = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        for (int j = 0; j < mat[0].length; j++) {
            int colSum = 0;
            for (int i = 0; i < mat.length; i++) colSum += mat[i][j];
            System.out.println("Sum of Column " + (j + 1) + ": " + colSum);
        }
    }
}
