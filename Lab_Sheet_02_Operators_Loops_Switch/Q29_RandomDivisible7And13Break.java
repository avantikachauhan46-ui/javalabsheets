// Question 29: Create a Java program to generate random integers between 1 and 100 and stop when a number divisible by both 7 and 13 is found using break.

import java.util.Random;

public class Q29_RandomDivisible7And13Break {
    public static void main(String[] args) {
        Random rand = new Random();
        while (true) {
            int num = rand.nextInt(100) + 1;
            System.out.print(num + " ");
            if (num % 7 == 0 && num % 13 == 0) {
                System.out.println("
Found number divisible by both 7 and 13: " + num);
                break;
            }
        }
    }
}
