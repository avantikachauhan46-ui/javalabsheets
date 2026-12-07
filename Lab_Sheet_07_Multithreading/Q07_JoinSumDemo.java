// Question 7: Create a thread summing numbers from 1 to 10,000. Use join() in main so 'Task finished' prints only after completion.

public class Q07_JoinSumDemo extends Thread {
    long sum = 0;
    public void run() {
        for (int i = 1; i <= 10000; i++) sum += i;
        System.out.println("Calculated Sum (1 to 10,000): " + sum);
    }

    public static void main(String[] args) throws InterruptedException {
        Q07_JoinSumDemo t = new Q07_JoinSumDemo();
        t.start();
        t.join();
        System.out.println("Task finished");
    }
}
