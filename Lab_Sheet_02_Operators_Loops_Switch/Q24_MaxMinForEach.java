// Question 24: Write a Java program to find the maximum and minimum values in an integer array using a for-each loop.

public class Q24_MaxMinForEach {
    public static void main(String[] args) {
        int[] arr = {34, 12, 89, 5, 67, 23};
        int max = arr[0], min = arr[0];

        for (int val : arr) {
            if (val > max) max = val;
            if (val < min) min = val;
        }
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
    }
}
