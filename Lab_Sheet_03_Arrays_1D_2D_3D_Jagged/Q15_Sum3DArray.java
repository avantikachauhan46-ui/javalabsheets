// Question 15: Create a Java program to find the sum of all elements in a 3-D array.

public class Q15_Sum3DArray {
    public static void main(String[] args) {
        int[][][] arr = {{{1, 2}, {3, 4}}, {{5, 6}, {7, 8}}};
        int sum = 0;
        for (int[][] layer : arr)
            for (int[] row : layer)
                for (int val : row)
                    sum += val;
        System.out.println("Sum of 3D array: " + sum);
    }
}
