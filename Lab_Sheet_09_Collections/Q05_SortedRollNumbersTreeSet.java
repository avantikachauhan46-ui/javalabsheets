// Question 5: Create a TreeSet<Integer> containing ten roll numbers in random order. Display them in sorted order.

import java.util.Arrays;
import java.util.TreeSet;

public class Q05_SortedRollNumbersTreeSet {
    public static void main(String[] args) {
        TreeSet<Integer> rollNos = new TreeSet<>(Arrays.asList(45, 11, 89, 22, 5, 76, 33, 12, 64, 26));
        System.out.println("Sorted Roll Numbers: " + rollNos);
    }
}
