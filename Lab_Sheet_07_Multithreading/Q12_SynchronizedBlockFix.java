// Question 12: Rewrite Question 11 using a synchronized block locking a dedicated lock object around balance updates.

class BlockSafeBankAccount {
    int balance = 2000;
    private final Object lock = new Object();

    void withdraw(int amount) {
        synchronized (lock) {
            if (balance >= amount) {
                balance -= amount;
            }
        }
    }
}

public class Q12_SynchronizedBlockFix {
    public static void main(String[] args) throws InterruptedException {
        BlockSafeBankAccount acc = new BlockSafeBankAccount();
        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) acc.withdraw(1);
        };
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start(); t2.start();
        t1.join(); t2.join();
        System.out.println("Final Balance (Synchronized Block): " + acc.balance);
    }
}
