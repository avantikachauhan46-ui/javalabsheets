// Question 2: Create an ArrayList<Integer> containing five marks. Display the first, last and middle elements using get().

import java.util.ArrayList;
import java.util.Arrays;

public class Q02_MarksListGet {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>(Arrays.asList(78, 85, 92, 88, 95));
        System.out.println("Marks List: " + marks);
        System.out.println("First Element: " + marks.get(0));
        System.out.println("Middle Element: " + marks.get(marks.size() / 2));
        System.out.println("Last Element: " + marks.get(marks.size() - 1));
    }
}
