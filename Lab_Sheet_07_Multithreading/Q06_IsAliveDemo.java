// Question 6: Demonstrate the use of isAlive() to check a thread's status before it starts, while it runs, and after it finishes.

public class Q06_IsAliveDemo extends Thread {
    public void run() {
        try { Thread.sleep(300); } catch (InterruptedException e) {}
    }

    public static void main(String[] args) throws InterruptedException {
        Q06_IsAliveDemo t = new Q06_IsAliveDemo();
        System.out.println("Before start(): isAlive = " + t.isAlive());
        t.start();
        System.out.println("While running: isAlive = " + t.isAlive());
        t.join();
        System.out.println("After finish: isAlive = " + t.isAlive());
    }
}
