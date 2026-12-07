// Question 24: Create a class Fibonacci with a method to display first N terms using local variables. Add a class variable seriesCount.

public class Q24_FibonacciSeriesCount {
    static int seriesCount = 0;

    void printSeries(int n) {
        seriesCount++;
        int a = 0, b = 1;
        System.out.print("Series #" + seriesCount + ": ");
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Q24_FibonacciSeriesCount f = new Q24_FibonacciSeriesCount();
        f.printSeries(7);
        f.printSeries(5);
    }
}
