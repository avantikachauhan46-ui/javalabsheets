// Question 8: Create a thread with Thread.MAX_PRIORITY and another with Thread.MIN_PRIORITY. Print each thread's priority before starting.

public class Q08_MaxMinPriority {
    public static void main(String[] args) {
        Thread tHigh = new Thread(() -> System.out.println("High priority thread running."));
        Thread tLow = new Thread(() -> System.out.println("Low priority thread running."));

        tHigh.setPriority(Thread.MAX_PRIORITY);
        tLow.setPriority(Thread.MIN_PRIORITY);

        System.out.println("tHigh Priority: " + tHigh.getPriority());
        System.out.println("tLow Priority: " + tLow.getPriority());

        tLow.start();
        tHigh.start();
    }
}
