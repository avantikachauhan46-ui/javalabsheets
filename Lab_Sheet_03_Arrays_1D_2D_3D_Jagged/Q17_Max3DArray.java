// Question 17: Create a Java program to find the maximum element in a 3-D array.

public class Q17_Max3DArray {
    public static void main(String[] args) {
        int[][][] arr = {{{12, 45}, {23, 89}}, {{34, 67}, {91, 10}}};
        int max = arr[0][0][0];
        for (int[][] l : arr)
            for (int[] r : l)
                for (int v : r)
                    if (v > max) max = v;
        System.out.println("Max in 3D array: " + max);
    }
}
