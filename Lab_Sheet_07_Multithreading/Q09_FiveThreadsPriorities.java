// Question 9: Create five threads, assign them priorities 1 through 10 in steps of ~2, start all of them, and observe completion order.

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
