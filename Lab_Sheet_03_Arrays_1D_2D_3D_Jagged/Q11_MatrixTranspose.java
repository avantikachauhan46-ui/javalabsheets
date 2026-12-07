// Question 11: Write a Java program to transpose a matrix.

public class Q11_MatrixTranspose {
    public static void main(String[] args) {
        int[][] mat = {{1, 2, 3}, {4, 5, 6}};
        int[][] trans = new int[3][2];

        for (int i = 0; i < 2; i++)
            for (int j = 0; j < 3; j++)
                trans[j][i] = mat[i][j];

        System.out.println("Transposed Matrix:");
        for (int[] row : trans) {
            for (int v : row) System.out.print(v + " ");
            System.out.println();
        }
    }
}
