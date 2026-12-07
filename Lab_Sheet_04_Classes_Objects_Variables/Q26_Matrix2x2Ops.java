// Question 26: Create a class Matrix with fields for 2x2 matrix and a class variable matrixType. Use local variables to add and subtract two matrices.

public class Q26_Matrix2x2Ops {
    int[][] data = new int[2][2];
    static String matrixType = "2x2 Square Matrix";

    Q26_Matrix2x2Ops(int[][] d) { this.data = d; }

    void addAndSubtract(Q26_Matrix2x2Ops other) {
        int[][] sum = new int[2][2];
        int[][] diff = new int[2][2];
        System.out.println("Type: " + matrixType);
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                sum[i][j] = this.data[i][j] + other.data[i][j];
                diff[i][j] = this.data[i][j] - other.data[i][j];
            }
        }
        System.out.println("Sum: [" + sum[0][0] + "," + sum[0][1] + "; " + sum[1][0] + "," + sum[1][1] + "]");
        System.out.println("Diff: [" + diff[0][0] + "," + diff[0][1] + "; " + diff[1][0] + "," + diff[1][1] + "]");
    }

    public static void main(String[] args) {
        Q26_Matrix2x2Ops m1 = new Q26_Matrix2x2Ops(new int[][]{{5, 6}, {7, 8}});
        Q26_Matrix2x2Ops m2 = new Q26_Matrix2x2Ops(new int[][]{{1, 2}, {3, 4}});
        m1.addAndSubtract(m2);
    }
}
