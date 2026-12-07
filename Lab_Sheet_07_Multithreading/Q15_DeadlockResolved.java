// Question 15: Fix Question 14 by ensuring both threads acquire Lock1 and Lock2 in the exact same order.

public class Q15_DeadlockResolved {
    static final Object Lock1 = new Object();
    static final Object Lock2 = new Object();

    public static void main(String[] args) {
        Runnable task = () -> {
            synchronized (Lock1) {
                System.out.println(Thread.currentThread().getName() + ": Acquired Lock1");
                try { Thread.sleep(50); } catch (InterruptedException e) {}
                synchronized (Lock2) {
                    System.out.println(Thread.currentThread().getName() + ": Acquired Lock2");
                }
            }
        };

        new Thread(task, "Thread-1").start();
        new Thread(task, "Thread-2").start();
    }
}
