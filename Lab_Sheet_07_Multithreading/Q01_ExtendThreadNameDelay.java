// Question 1: Create a thread by extending Thread class and print your name 5 times with a 200 ms delay between each print.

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
