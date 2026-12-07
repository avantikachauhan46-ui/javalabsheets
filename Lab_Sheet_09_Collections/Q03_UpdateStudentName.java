// Question 3: Create an ArrayList<String>. Replace the second student name using set() and remove the fourth student.

import java.util.ArrayList;
import java.util.Arrays;

public class Q03_UpdateStudentName {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Avantika", "Saanvi", "Tanisha", "Riya", "Vanshika"));
        System.out.println("Original List: " + list);
        list.set(1, "Aayushi"); // Replace 2nd student (index 1)
        list.remove(3);         // Remove 4th student (index 3)
        System.out.println("Updated List: " + list);
    }
}
