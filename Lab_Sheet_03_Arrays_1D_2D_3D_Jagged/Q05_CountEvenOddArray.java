// Question 5: Write a Java program to count even and odd numbers in an array.

public class Q05_CountEvenOddArray {
    public static void main(String[] args) {
        int[] arr = {11, 22, 33, 44, 55, 66};
        int even = 0, odd = 0;
        for (int x : arr) {
            if (x % 2 == 0) even++;
            else odd++;
        }
        System.out.println("Even count: " + even + ", Odd count: " + odd);
    }
}
