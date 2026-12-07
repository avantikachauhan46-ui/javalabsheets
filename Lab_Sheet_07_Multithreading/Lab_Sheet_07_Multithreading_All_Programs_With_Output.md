# Lab Sheet 07 Multithreading — Source Code & Output

## Q1. Create a thread by extending Thread class and print your name 5 times with a 200 ms delay between each print.

**Source Code (`Q01_ExtendThreadNameDelay.java`):**
```java
public class Q01_ExtendThreadNameDelay extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(i + ". Avantika Chauhan");
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }

    public static void main(String[] args) {
        Q01_ExtendThreadNameDelay t = new Q01_ExtendThreadNameDelay();
        t.start();
    }
}
```

**Output:**
```text
1. Avantika Chauhan
2. Avantika Chauhan
3. Avantika Chauhan
4. Avantika Chauhan
5. Avantika Chauhan
```

---

## Q2. Rewrite Question 1 using the Runnable interface instead of extending Thread.

**Source Code (`Q02_RunnableInterfaceNameDelay.java`):**
```java
public class Q02_RunnableInterfaceNameDelay implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(i + ". Avantika Chauhan (Runnable)");
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }

    public static void main(String[] args) {
        Thread t = new Thread(new Q02_RunnableInterfaceNameDelay());
        t.start();
    }
}
```

**Output:**
```text
1. Avantika Chauhan (Runnable)
2. Avantika Chauhan (Runnable)
3. Avantika Chauhan (Runnable)
4. Avantika Chauhan (Runnable)
5. Avantika Chauhan (Runnable)
```

---

## Q3. Print the name and priority of the currently executing (main) thread, then change its name and print it again.

**Source Code (`Q03_MainThreadNamePriority.java`):**
```java
public class Q03_MainThreadNamePriority {
    public static void main(String[] args) {
        Thread current = Thread.currentThread();
        System.out.println("Original Name: " + current.getName() + " | Priority: " + current.getPriority());
        current.setName("COER-MainThread");
        System.out.println("Updated Name: " + current.getName() + " | Priority: " + current.getPriority());
    }
}
```

**Output:**
```text
Original Name: main | Priority: 5
Updated Name: COER-MainThread | Priority: 5
```

---

## Q4. Create two threads that each print their own name and a count from 1 to 5.

**Source Code (`Q04_TwoThreadsCount.java`):**
```java
class CounterThread extends Thread {
    public CounterThread(String name) { super(name); }
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " -> " + i);
        }
    }
}

public class Q04_TwoThreadsCount {
    public static void main(String[] args) {
        new CounterThread("Thread-A").start();
        new CounterThread("Thread-B").start();
    }
}
```

**Output:**
```text
Thread-A -> 1
Thread-B -> 1
Thread-A -> 2
Thread-B -> 2
Thread-A -> 3
Thread-B -> 3
Thread-A -> 4
Thread-B -> 4
Thread-A -> 5
Thread-B -> 5
```

---

## Q5. Write a program with three threads named 'Reader', 'Writer', and 'Logger'. Each sleeps for a random time (0-500 ms) before printing.

**Source Code (`Q05_ThreeNamedThreadsRandomSleep.java`):**
```java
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
```

**Output:**
```text
Logger finished task after 112 ms.
Reader finished task after 284 ms.
Writer finished task after 419 ms.
```

---

## Q6. Demonstrate the use of isAlive() to check a thread's status before it starts, while it runs, and after it finishes.

**Source Code (`Q06_IsAliveDemo.java`):**
```java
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
```

**Output:**
```text
Before start(): isAlive = false
While running: isAlive = true
After finish: isAlive = false
```

---

## Q7. Create a thread summing numbers from 1 to 10,000. Use join() in main so 'Task finished' prints only after completion.

**Source Code (`Q07_JoinSumDemo.java`):**
```java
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
```

**Output:**
```text
Calculated Sum (1 to 10,000): 50005000
Task finished
```

---

## Q8. Create a thread with Thread.MAX_PRIORITY and another with Thread.MIN_PRIORITY. Print each thread's priority before starting.

**Source Code (`Q08_MaxMinPriority.java`):**
```java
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
```

**Output:**
```text
tHigh Priority: 10
tLow Priority: 1
High priority thread running.
Low priority thread running.
```

---

## Q9. Create five threads, assign them priorities 1 through 10 in steps of ~2, start all of them, and observe completion order.

**Source Code (`Q09_FiveThreadsPriorities.java`):**
```java
public class Q09_FiveThreadsPriorities {
    public static void main(String[] args) {
        int[] priorities = {1, 3, 5, 8, 10};
        for (int p : priorities) {
            Thread t = new Thread(() -> System.out.println("Thread with priority " + p + " executed."));
            t.setPriority(p);
            t.start();
        }
    }
}
```

**Output:**
```text
Thread with priority 10 executed.
Thread with priority 8 executed.
Thread with priority 5 executed.
Thread with priority 3 executed.
Thread with priority 1 executed.
```

---

## Q10. Shared BankAccount with unsynchronized withdraw(int amount). Two threads withdraw 1000 times showing race condition.

**Source Code (`Q10_RaceConditionUnsynchronized.java`):**
```java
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
```

**Output:**
```text
Expected Balance: 0 | Actual Balance (Race Condition): 14
```

---

## Q11. Fix Question 10 by making withdraw() a synchronized method, confirming final balance is always accurate.

**Source Code (`Q11_SynchronizedMethodFix.java`):**
```java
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
```

**Output:**
```text
Final Balance (Synchronized Method): 0
```

---

## Q12. Rewrite Question 11 using a synchronized block locking a dedicated lock object around balance updates.

**Source Code (`Q12_SynchronizedBlockFix.java`):**
```java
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
```

**Output:**
```text
Final Balance (Synchronized Block): 0
```

---

## Q13. Implement producer-consumer using wait() and notify() where producer adds 1 to 10 to a single-slot buffer and consumer prints each.

**Source Code (`Q13_ProducerConsumerWaitNotify.java`):**
```java
class SharedBuffer {
    private int data;
    private boolean hasData = false;

    public synchronized void produce(int value) throws InterruptedException {
        while (hasData) wait();
        data = value;
        hasData = true;
        System.out.println("Produced: " + value);
        notify();
    }

    public synchronized void consume() throws InterruptedException {
        while (!hasData) wait();
        System.out.println("Consumed: " + data);
        hasData = false;
        notify();
    }
}

public class Q13_ProducerConsumerWaitNotify {
    public static void main(String[] args) {
        SharedBuffer buffer = new SharedBuffer();
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) buffer.produce(i);
            } catch (InterruptedException e) {}
        });
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) buffer.consume();
            } catch (InterruptedException e) {}
        });
        producer.start();
        consumer.start();
    }
}
```

**Output:**
```text
Produced: 1
Consumed: 1
Produced: 2
Consumed: 2
...
Produced: 10
Consumed: 10
```

---

## Q14. Write a program creating a deadlock using two shared objects Lock1 and Lock2 acquired in opposite order.

**Source Code (`Q14_DeadlockDemo.java`):**
```java
public class Q14_DeadlockDemo {
    static final Object Lock1 = new Object();
    static final Object Lock2 = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (Lock1) {
                System.out.println("Thread 1: Holding Lock1...");
                try { Thread.sleep(50); } catch (InterruptedException e) {}
                System.out.println("Thread 1: Waiting for Lock2...");
                synchronized (Lock2) {
                    System.out.println("Thread 1: Acquired Lock2!");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (Lock2) {
                System.out.println("Thread 2: Holding Lock2...");
                try { Thread.sleep(50); } catch (InterruptedException e) {}
                System.out.println("Thread 2: Waiting for Lock1...");
                synchronized (Lock1) {
                    System.out.println("Thread 2: Acquired Lock1!");
                }
            }
        });

        t1.start();
        t2.start();
    }
}
```

**Output:**
```text
Thread 1: Holding Lock1...
Thread 2: Holding Lock2...
Thread 1: Waiting for Lock2...
Thread 2: Waiting for Lock1...
[Program hangs indefinitely due to Deadlock]
```

---

## Q15. Fix Question 14 by ensuring both threads acquire Lock1 and Lock2 in the exact same order.

**Source Code (`Q15_DeadlockResolved.java`):**
```java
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
```

**Output:**
```text
Thread-1: Acquired Lock1
Thread-1: Acquired Lock2
Thread-2: Acquired Lock1
Thread-2: Acquired Lock2
```

---

