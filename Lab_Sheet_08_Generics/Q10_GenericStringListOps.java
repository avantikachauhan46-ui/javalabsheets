// Question 10: Create an ArrayList<String> containing five student names. Perform add(), get(), set(), remove() and size().

import java.util.ArrayList;

public class Q10_GenericStringListOps {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Avantika");
        students.add("Saanvi");
        students.add("Riya");
        students.add("Tanisha");
        students.add("Vanshika");

        System.out.println("Initial List: " + students);
        System.out.println("Element at index 1 (get): " + students.get(1));
        students.set(2, "Aayushi");
        System.out.println("After set(2, 'Aayushi'): " + students);
        students.remove(3);
        System.out.println("After remove(3): " + students);
        System.out.println("Current Size: " + students.size());
    }
}
