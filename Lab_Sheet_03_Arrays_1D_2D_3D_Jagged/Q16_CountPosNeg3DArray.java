// Question 16: Write a Java program to count positive and negative numbers in a 3-D array.

public class Q16_CountPosNeg3DArray {
    public static void main(String[] args) {
        int[][][] arr = {{{1, -2}, {3, -4}}, {{-5, 6}, {7, 8}}};
        int pos = 0, neg = 0;
        for (int[][] l : arr)
            for (int[] r : l)
                for (int v : r) {
                    if (v > 0) pos++;
                    else if (v < 0) neg++;
                }
        System.out.println("Positive: " + pos + ", Negative: " + neg);
    }
}
