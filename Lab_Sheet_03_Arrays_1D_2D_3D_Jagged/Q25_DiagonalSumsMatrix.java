// Question 25: Find the sum of the main diagonal and secondary diagonal elements of a square matrix.

public class Q25_DiagonalSumsMatrix {
    public static void main(String[] args) {
        int[][] mat = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int mainSum = 0, secSum = 0;
        int n = mat.length;

        for (int i = 0; i < n; i++) {
            mainSum += mat[i][i];
            secSum += mat[i][n - 1 - i];
        }
        System.out.println("Main Diagonal Sum: " + mainSum);
        System.out.println("Secondary Diagonal Sum: " + secSum);
    }
}
