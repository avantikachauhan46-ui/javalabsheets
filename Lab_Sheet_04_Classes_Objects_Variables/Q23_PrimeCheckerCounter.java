// Question 23: Create a class PrimeChecker with a method using local variables to check prime. Add a class variable totalPrimeChecks.

public class Q23_PrimeCheckerCounter {
    static int totalPrimeChecks = 0;

    boolean isPrime(int n) {
        totalPrimeChecks++;
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Q23_PrimeCheckerCounter pc = new Q23_PrimeCheckerCounter();
        System.out.println("17 is Prime: " + pc.isPrime(17));
        System.out.println("20 is Prime: " + pc.isPrime(20));
        System.out.println("Total Prime Checks: " + totalPrimeChecks);
    }
}
