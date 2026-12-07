// Question 7: Create an ArrayList<Integer> and demonstrate Collections.sort(), reverse(), max(), min() and frequency().

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Q07_CollectionsUtilityMethods {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>(Arrays.asList(20, 10, 40, 20, 30, 20));
        System.out.println("Original: " + nums);
        Collections.sort(nums);
        System.out.println("Sorted: " + nums);
        Collections.reverse(nums);
        System.out.println("Reversed: " + nums);
        System.out.println("Max: " + Collections.max(nums));
        System.out.println("Min: " + Collections.min(nums));
        System.out.println("Frequency of 20: " + Collections.frequency(nums, 20));
    }
}
