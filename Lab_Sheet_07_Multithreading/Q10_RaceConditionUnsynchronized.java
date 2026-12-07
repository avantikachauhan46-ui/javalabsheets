// Question 10: Shared BankAccount with unsynchronized withdraw(int amount). Two threads withdraw 1000 times showing race condition.

class UnsafeBankAccount {
    int balance = 2000;
    void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
        }
    }
}

public class Q10_RaceConditionUnsynchronized {
    public static void main(String[] args) throws InterruptedException {
        UnsafeBankAccount acc = new UnsafeBankAccount();
        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) acc.withdraw(1);
        };
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start(); t2.start();
        t1.join(); t2.join();
        System.out.println("Expected Balance: 0 | Actual Balance (Race Condition): " + acc.balance);
    }
}
