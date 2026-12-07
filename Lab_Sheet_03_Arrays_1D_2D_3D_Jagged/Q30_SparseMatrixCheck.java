// Question 30: Check if a given matrix is a sparse matrix (more zero elements than non-zero).

public class Q30_SparseMatrixCheck {
    public static void main(String[] args) {
        int[][] mat = {{0, 0, 3}, {0, 0, 0}, {4, 0, 0}};
        int zeros = 0, nonZeros = 0;

        for (int[] row : mat) {
            for (int val : row) {
                if (val == 0) zeros++;
                else nonZeros++;
            }
        }

        if (zeros > nonZeros) System.out.println("Matrix is a Sparse Matrix.");
        else System.out.println("Matrix is NOT a Sparse Matrix.");
    }
}
