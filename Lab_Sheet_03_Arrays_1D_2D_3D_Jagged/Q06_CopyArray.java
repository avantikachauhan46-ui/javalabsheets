// Question 6: Create a Java program to copy all elements from one array to another.

import java.util.Arrays;

public class Q06_CopyArray {
    public static void main(String[] args) {
        int[] src = {5, 10, 15, 20, 25};
        int[] dest = new int[src.length];

        for (int i = 0; i < src.length; i++) {
            dest[i] = src[i];
        }
        System.out.println("Copied array: " + Arrays.toString(dest));
    }
}
