// Question 15: Create a student collection management program using ArrayList (insertion order), HashSet (unique IDs), TreeSet (sorted IDs), and ListIterator.

import java.util.ArrayList;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.TreeSet;

public class Q15_MiniStudentCollectionManagement {
    public static void main(String[] args) {
        ArrayList<String> studentRecords = new ArrayList<>();
        HashSet<Integer> uniqueIds = new HashSet<>();
        TreeSet<Integer> sortedIds = new TreeSet<>();

        int[] ids = {104, 101, 103, 102};
        String[] names = {"Riya", "Avantika", "Tanisha", "Saanvi"};

        for (int i = 0; i < ids.length; i++) {
            if (uniqueIds.add(ids[i])) {
                sortedIds.add(ids[i]);
                studentRecords.add(ids[i] + " - " + names[i]);
            }
        }

        System.out.println("Total Students: " + studentRecords.size());
        System.out.println("Unique IDs (HashSet): " + uniqueIds);
        System.out.println("Sorted IDs (TreeSet): " + sortedIds);
        System.out.println("Search ID 101 exists: " + uniqueIds.contains(101));

        System.out.println("Forward Traversal (ArrayList via ListIterator):");
        ListIterator<String> it = studentRecords.listIterator();
        while (it.hasNext()) System.out.println("  " + it.next());

        System.out.println("Backward Traversal:");
        while (it.hasPrevious()) System.out.println("  " + it.previous());
    }
}
