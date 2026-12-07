// Question 28: Write a Java program to print numbers from 1 to 50, skipping all numbers that are perfect squares using continue.

public class Q28_SkipPerfectSquaresContinue {
    public static void main(String[] args) {
        for (int i = 1; i <= 50; i++) {
            int root = (int) Math.sqrt(i);
            if (root * root == i) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
