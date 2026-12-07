// Question 4: Create two threads that each print their own name and a count from 1 to 5.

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
