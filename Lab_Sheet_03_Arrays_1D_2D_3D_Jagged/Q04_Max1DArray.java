// Question 4: Create a Java program to find the maximum element in an array.

public class Q04_Max1DArray {
    public static void main(String[] args) {
        int[] arr = {14, 78, 23, 95, 41};
        int max = arr[0];
        for (int x : arr) {
            if (x > max) max = x;
        }
        System.out.println("Maximum element: " + max);
    }
}
