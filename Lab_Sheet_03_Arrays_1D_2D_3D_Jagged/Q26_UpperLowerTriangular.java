// Question 26: Display the upper and lower triangular parts of a square matrix separately.

public class Q26_UpperLowerTriangular {
    public static void main(String[] args) {
        int[][] mat = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int n = mat.length;

        System.out.println("Upper Triangular:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) System.out.print((j >= i ? mat[i][j] : 0) + " ");
            System.out.println();
        }

        System.out.println("Lower Triangular:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) System.out.print((j <= i ? mat[i][j] : 0) + " ");
            System.out.println();
        }
    }
}
