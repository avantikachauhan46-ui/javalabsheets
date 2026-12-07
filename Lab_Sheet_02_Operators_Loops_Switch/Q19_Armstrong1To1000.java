// Question 19: Create a Java program to print all Armstrong numbers between 1 and 1000 using a for loop.

public class Q19_Armstrong1To1000 {
    public static void main(String[] args) {
        System.out.print("Armstrong numbers (1-1000): ");
        for (int num = 1; num <= 1000; num++) {
            int temp = num, sum = 0;
            int digits = String.valueOf(num).length();
            while (temp > 0) {
                int d = temp % 10;
                sum += Math.pow(d, digits);
                temp /= 10;
            }
            if (sum == num) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }
}
