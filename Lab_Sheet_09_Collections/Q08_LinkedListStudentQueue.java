// Question 8: Create a LinkedList<String> representing students waiting for a lab. Use addFirst(), addLast(), removeFirst() and removeLast().

import java.util.LinkedList;

public class Q08_LinkedListStudentQueue {
    public static void main(String[] args) {
        LinkedList<String> queue = new LinkedList<>();
        queue.add("Riya");
        queue.addFirst("Avantika");
        queue.addLast("Saanvi");
        queue.addLast("Tanisha");
        System.out.println("Lab Queue: " + queue);

        queue.removeFirst();
        queue.removeLast();
        System.out.println("After removeFirst & removeLast: " + queue);
    }
}
