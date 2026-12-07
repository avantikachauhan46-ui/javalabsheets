// Question 8: Create a Java program to find the sum of all elements in a matrix.

public class Q08_MatrixSumAll {
    public static void main(String[] args) {
        int[][] mat = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int sum = 0;
        for (int[] row : mat)
            for (int val : row)
                sum += val;
        System.out.println("Sum of all matrix elements: " + sum);
    }
}
