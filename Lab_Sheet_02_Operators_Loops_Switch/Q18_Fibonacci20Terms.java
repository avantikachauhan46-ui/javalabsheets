// Question 18: Write a Java program to print the first 20 terms of the Fibonacci sequence using a for loop.

public class Q18_Fibonacci20Terms {
    public static void main(String[] args) {
        int n1 = 0, n2 = 1;
        System.out.print("First 20 Fibonacci terms: ");
        for (int i = 1; i <= 20; i++) {
            System.out.print(n1 + " ");
            int next = n1 + n2;
            n1 = n2;
            n2 = next;
        }
        System.out.println();
    }
}
