// Question 9: Create a List<String> and use ListIterator to traverse it. Use set() to replace one element and add() to insert an element during iteration.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

public class Q09_ListIteratorModification {
    public static void main(String[] args) {
        List<String> items = new ArrayList<>(Arrays.asList("Java", "C", "Python"));
        ListIterator<String> it = items.listIterator();

        while (it.hasNext()) {
            String val = it.next();
            if (val.equals("C")) {
                it.set("C++");
                it.add("JavaScript");
            }
        }
        System.out.println("Modified List: " + items);
    }
}
