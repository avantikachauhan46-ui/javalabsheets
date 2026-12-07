// Question 10: Create an ArrayList<Integer> and HashSet<Integer> using the same input values. Display both and explain the difference in duplicates and ordering.

import java.util.ArrayList;
import java.util.HashSet;

public class Q10_ListVsSetExperiment {
    public static void main(String[] args) {
        int[] inputs = {50, 10, 30, 10, 50, 20};
        ArrayList<Integer> list = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();

        for (int n : inputs) {
            list.add(n);
            set.add(n);
        }

        System.out.println("ArrayList (preserves insertion order & duplicates): " + list);
        System.out.println("HashSet (removes duplicates, unordered/hash-based): " + set);
    }
}
