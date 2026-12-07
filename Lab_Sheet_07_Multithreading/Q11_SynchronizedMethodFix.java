// Question 11: Fix Question 10 by making withdraw() a synchronized method, confirming final balance is always accurate.

class SafeBankAccount {
    int balance = 2000;
    synchronized void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
        }
    }
}

public class Q11_SynchronizedMethodFix {
    public static void main(String[] args) throws InterruptedException {
        SafeBankAccount acc = new SafeBankAccount();
        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) acc.withdraw(1);
        };
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start(); t2.start();
        t1.join(); t2.join();
        System.out.println("Final Balance (Synchronized Method): " + acc.balance);
    }
}
