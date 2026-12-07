// Question 3: Print the name and priority of the currently executing (main) thread, then change its name and print it again.

public class Q03_MainThreadNamePriority {
    public static void main(String[] args) {
        Thread current = Thread.currentThread();
        System.out.println("Original Name: " + current.getName() + " | Priority: " + current.getPriority());
        current.setName("COER-MainThread");
        System.out.println("Updated Name: " + current.getName() + " | Priority: " + current.getPriority());
    }
}
