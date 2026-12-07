// Question 1: Create an ArrayList<String> containing ten student names. Display all names and the total size.

import java.util.ArrayList;

public class Q01_StudentListArrayList {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Avantika");
        students.add("Saanvi");
        students.add("Tanisha");
        students.add("Riya");
        students.add("Vanshika");
        students.add("Aniket");
        students.add("Aarav");
        students.add("Priya");
        students.add("Neha");
        students.add("Rohan");

        System.out.println("Student Names: " + students);
        System.out.println("Total Size: " + students.size());
    }
}
