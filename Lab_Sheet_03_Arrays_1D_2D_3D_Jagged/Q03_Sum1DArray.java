// Question 3: Write a Java program to find the sum of all elements in a 1-D array.

public class Q03_Sum1DArray {
    public static void main(String[] args) {
        int[] arr = {12, 25, 33, 10, 20};
        int sum = 0;
        for (int x : arr) sum += x;
        System.out.println("Sum of array elements: " + sum);
    }
}
