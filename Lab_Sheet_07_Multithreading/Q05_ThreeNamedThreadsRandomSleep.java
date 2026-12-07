// Question 5: Write a program with three threads named 'Reader', 'Writer', and 'Logger'. Each sleeps for a random time (0-500 ms) before printing.

import java.util.Random;

class WorkerTask extends Thread {
    public WorkerTask(String name) { super(name); }
    public void run() {
        try {
            int delay = new Random().nextInt(501);
            Thread.sleep(delay);
            System.out.println(getName() + " finished task after " + delay + " ms.");
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

public class Q05_ThreeNamedThreadsRandomSleep {
    public static void main(String[] args) {
        new WorkerTask("Reader").start();
        new WorkerTask("Writer").start();
        new WorkerTask("Logger").start();
    }
}
