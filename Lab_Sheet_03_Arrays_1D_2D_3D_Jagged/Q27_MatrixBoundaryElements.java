// Question 27: Print only the boundary elements of a matrix.

public class Q27_MatrixBoundaryElements {
    public static void main(String[] args) {
        int[][] mat = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int rows = mat.length, cols = mat[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (i == 0 || i == rows - 1 || j == 0 || j == cols - 1)
                    System.out.print(mat[i][j] + " ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }
}
