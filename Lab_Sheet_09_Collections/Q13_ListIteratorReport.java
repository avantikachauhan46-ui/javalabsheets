// Question 13: Create an ArrayList<String> of five course names. Use ListIterator to display the list forward and backward, and demonstrate nextIndex() and previousIndex().

import java.util.ArrayList;
import java.util.Arrays;
import java.util.ListIterator;

public class Q13_ListIteratorReport {
    public static void main(String[] args) {
        ArrayList<String> courses = new ArrayList<>(Arrays.asList("Java", "DBMS", "OS", "CN", "AI"));
        ListIterator<String> it = courses.listIterator();

        System.out.println("Forward Traversal:");
        while (it.hasNext()) {
            System.out.println("Index " + it.nextIndex() + ": " + it.next());
        }

        System.out.println("Backward Traversal:");
        while (it.hasPrevious()) {
            System.out.println("Index " + it.previousIndex() + ": " + it.previous());
        }
    }
}
