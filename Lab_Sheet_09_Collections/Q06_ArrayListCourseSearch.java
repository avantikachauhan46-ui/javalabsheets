// Question 6: Create an ArrayList<String> of course names. Ask the user for a course and use contains() to check whether it exists.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Q06_ArrayListCourseSearch {
    public static void main(String[] args) {
        ArrayList<String> courses = new ArrayList<>(Arrays.asList("BCA", "MCA", "B.Tech", "BBA", "MBA"));
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter course name to search: ");
        String target = sc.nextLine();

        if (courses.contains(target)) {
            System.out.println(target + " is available.");
        } else {
            System.out.println(target + " is NOT available.");
        }
        sc.close();
    }
}
