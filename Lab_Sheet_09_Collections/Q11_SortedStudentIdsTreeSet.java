// Question 11: Create a TreeSet<Integer> for student IDs. Add duplicate IDs and display the unique sorted IDs. Also demonstrate first(), last(), higher() and lower().

import java.util.TreeSet;

public class Q11_SortedStudentIdsTreeSet {
    public static void main(String[] args) {
        TreeSet<Integer> ids = new TreeSet<>();
        ids.add(105);
        ids.add(101);
        ids.add(110);
        ids.add(105);
        ids.add(103);

        System.out.println("Unique Sorted IDs: " + ids);
        System.out.println("First ID: " + ids.first());
        System.out.println("Last ID: " + ids.last());
        System.out.println("Higher than 103: " + ids.higher(103));
        System.out.println("Lower than 105: " + ids.lower(105));
    }
}
