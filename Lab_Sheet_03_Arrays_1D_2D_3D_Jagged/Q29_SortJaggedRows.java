// Question 29: Sort the elements of each row in a jagged array.

import java.util.Arrays;

public class Q29_SortJaggedRows {
    public static void main(String[] args) {
        int[][] jagged = {
            {9, 2, 5},
            {8, 1, 7, 3},
            {6, 4}
        };

        for (int i = 0; i < jagged.length; i++) {
            Arrays.sort(jagged[i]);
            System.out.println("Sorted Row " + i + ": " + Arrays.toString(jagged[i]));
        }
    }
}
