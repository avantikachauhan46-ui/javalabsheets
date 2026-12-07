// Question 7: Create a Java program to accumulate rainfall data for 7 days using += and find the total.

import java.util.Scanner;

public class Q07_RainfallAccumulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double totalRainfall = 0.0;

        for (int day = 1; day <= 7; day++) {
            System.out.print("Enter rainfall (mm) for Day " + day + ": ");
            double rain = sc.nextDouble();
            totalRainfall += rain;
        }
        System.out.println("Total 7-day rainfall: " + totalRainfall + " mm");
        sc.close();
    }
}
