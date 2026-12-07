// Question 2: Rewrite Question 1 using the Runnable interface instead of extending Thread.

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
