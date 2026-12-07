// Question 25: Create a class Factorial with a method to compute factorial using local variables. Add a class variable totalCalls.

public class Q25_FactorialCallsCount {
    static int totalCalls = 0;

    long compute(int n) {
        totalCalls++;
        long fact = 1;
        for (int i = 2; i <= n; i++) fact *= i;
        return fact;
    }

    public static void main(String[] args) {
        Q25_FactorialCallsCount f = new Q25_FactorialCallsCount();
        System.out.println("5! = " + f.compute(5));
        System.out.println("6! = " + f.compute(6));
        System.out.println("Total Calls: " + totalCalls);
    }
}
