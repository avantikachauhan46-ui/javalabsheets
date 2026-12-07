// Question 14: Create an ArrayList<T> and a generic method that displays all elements of the list. Test with ArrayList<Integer> and ArrayList<String>.

import java.util.ArrayList;
import java.util.Arrays;

public class Q14_GenericMethodArrayList {
    public static <T> void printList(ArrayList<T> list) {
        for (T item : list) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        ArrayList<Integer> intList = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        ArrayList<String> strList = new ArrayList<>(Arrays.asList("COER", "Roorkee", "BCA"));

        printList(intList);
        printList(strList);
    }
}
