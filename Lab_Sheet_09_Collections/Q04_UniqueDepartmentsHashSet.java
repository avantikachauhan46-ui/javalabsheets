// Question 4: Create a HashSet<String> containing department names with duplicates. Display the resulting unique departments.

import java.util.HashSet;

public class Q04_UniqueDepartmentsHashSet {
    public static void main(String[] args) {
        HashSet<String> depts = new HashSet<>();
        depts.add("Computer Applications");
        depts.add("Engineering");
        depts.add("Management");
        depts.add("Computer Applications");
        depts.add("Engineering");

        System.out.println("Unique Departments: " + depts);
    }
}
